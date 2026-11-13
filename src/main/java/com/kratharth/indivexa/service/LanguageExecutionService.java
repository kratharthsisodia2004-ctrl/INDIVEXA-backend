
package com.kratharth.indivexa.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class LanguageExecutionService {

    public String normalizeLanguage(String language) {
        if (language == null || language.isBlank()) {
            throw new IllegalArgumentException(
                    "Programming language is required");
        }

        return switch (language.trim().toUpperCase(Locale.ROOT)) {
            case "JAVA" -> "JAVA";
            case "PYTHON", "PYTHON3" -> "PYTHON";
            case "CPP", "C++" -> "CPP";
            case "JAVASCRIPT", "JS", "NODE" -> "JAVASCRIPT";
            default -> throw new IllegalArgumentException(
                    "Unsupported language: " + language);
        };
    }

    public String execute(
            String language,
            String submittedCode,
            String runnerCode,
            String input,
            long timeoutSeconds
    ) throws IOException, InterruptedException {

        String lang = normalizeLanguage(language);
        Path directory = Files.createTempDirectory("indivexa-");

        try {
            List<String> compileCommand = null;
            List<String> runCommand;

            switch (lang) {
                case "JAVA" -> {
                    Path solution = directory.resolve("Solution.java");
                    Path runner = directory.resolve("Runner.java");

                    Files.writeString(solution, submittedCode,
                            StandardCharsets.UTF_8);
                    Files.writeString(runner, runnerCode,
                            StandardCharsets.UTF_8);

                    compileCommand = List.of(
                            "javac", "-encoding", "UTF-8",
                            "-d", directory.toString(),
                            solution.toString(), runner.toString());

                    runCommand = List.of(
                            "java", "-cp", directory.toString(), "Runner");
                }

                case "PYTHON" -> {
                    Path source = directory.resolve("main.py");
                    Files.writeString(source,
                            submittedCode + "\n" + runnerCode,
                            StandardCharsets.UTF_8);
                    runCommand = List.of("python3", source.toString());
                }

                case "JAVASCRIPT" -> {
                    Path source = directory.resolve("main.js");
                    Files.writeString(source,
                            submittedCode + "\n" + runnerCode,
                            StandardCharsets.UTF_8);
                    runCommand = List.of("node", source.toString());
                }

                case "CPP" -> {
                    Path source = directory.resolve("main.cpp");
                    Path executable = directory.resolve("main");

                    Files.writeString(source,
                            "#include <bits/stdc++.h>\nusing namespace std;\n"
                                    + submittedCode + "\n" + runnerCode,
                            StandardCharsets.UTF_8);

                    compileCommand = List.of(
                            "clang++", "-std=c++17", "-O2",
                            source.toString(), "-o", executable.toString());

                    runCommand = List.of(executable.toString());
                }

                default -> throw new IllegalArgumentException(
                        "Unsupported language: " + lang);
            }

            if (compileCommand != null) {
                try {
                    runCommand(compileCommand, "", 10);
                } catch (IllegalStateException e) {
                    throw new IllegalStateException(
                            "COMPILE_ERROR: " + e.getMessage(), e);
                }
            }

            return runCommand(runCommand, input, timeoutSeconds);

        } finally {
            try (var paths = Files.walk(directory)) {
                paths.sorted((a, b) -> b.compareTo(a))
                        .forEach(path -> {
                            try {
                                Files.deleteIfExists(path);
                            } catch (IOException ignored) {
                                // Best-effort cleanup
                            }
                        });
            } catch (IOException ignored) {
                // Best-effort cleanup
            }
        }
    }

    private String runCommand(
            List<String> command,
            String input,
            long timeoutSeconds
    ) throws IOException, InterruptedException {

        Process process = new ProcessBuilder(command)
                .redirectErrorStream(true)
                .start();

        CompletableFuture<byte[]> outputFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return process.getInputStream().readAllBytes();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });

        try {
            try {
                if (input != null && !input.isEmpty()) {
                    process.getOutputStream().write(
                            input.getBytes(StandardCharsets.UTF_8));
                }
            } finally {
                process.getOutputStream().close();
            }

            if (!process.waitFor(timeoutSeconds, TimeUnit.SECONDS)) {
                process.destroyForcibly();
                process.waitFor();
                throw new IllegalStateException(
                        "TIME_LIMIT_EXCEEDED: Execution timed out");
            }

           byte[] bytes;

try {
    bytes = outputFuture.get(2, TimeUnit.SECONDS);
} catch (java.util.concurrent.ExecutionException e) {
    throw new IOException("Failed to read process output", e);
}
            String output = new String(bytes, StandardCharsets.UTF_8);

            if (process.exitValue() != 0) {
                throw new IllegalStateException(
                        "RUNTIME_ERROR: " + output);
            }

            return output;

        } catch (TimeoutException e) {
            process.destroyForcibly();
            throw new IllegalStateException(
                    "RUNTIME_ERROR: Could not collect process output");
        } finally {
            if (process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }
}
