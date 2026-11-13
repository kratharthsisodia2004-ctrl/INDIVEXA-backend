
package com.kratharth.indivexa.service;

import com.kratharth.indivexa.entity.Problem;
import com.kratharth.indivexa.entity.Submission;
import com.kratharth.indivexa.entity.TestCase;
import com.kratharth.indivexa.entity.User;
import com.kratharth.indivexa.repository.TestCaseRepository;
import com.kratharth.indivexa.repository.UserRepository;
import com.kratharth.indivexa.service.judge.ProblemJudge;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JudgeService {

    private final TestCaseRepository testCaseRepository;
    private final SubmissionService submissionService;
    private final UserRepository userRepository;
    private final List<ProblemJudge> problemJudges;
    private final LanguageExecutionService languageExecutionService;

    public JudgeService(
            TestCaseRepository testCaseRepository,
            SubmissionService submissionService,
            UserRepository userRepository,
            List<ProblemJudge> problemJudges,
            LanguageExecutionService languageExecutionService) {

        this.testCaseRepository = testCaseRepository;
        this.submissionService = submissionService;
        this.userRepository = userRepository;
        this.problemJudges = problemJudges;
        this.languageExecutionService = languageExecutionService;
    }

    public void judge(Submission submission) {

        try {
            Problem problem = submission.getProblem();

            List<TestCase> testCases =
                    testCaseRepository.findByProblemId(problem.getId());

            if (testCases.isEmpty()) {
                setResult(submission, "NO_TEST_CASES",
                        "No test cases found");
                return;
            }

            String language;

            try {
                language = languageExecutionService.normalizeLanguage(
                        submission.getLanguage());
            } catch (IllegalArgumentException e) {
                setResult(submission, "LANGUAGE_NOT_SUPPORTED",
                        e.getMessage());
                return;
            }

            ProblemJudge registeredJudge = problemJudges.stream()
                    .filter(judge ->
                            judge.getJudgeType().equals(
                                    problem.getJudgeType()))
                    .findFirst()
                    .orElse(null);

            if (registeredJudge == null) {
                setResult(submission, "JUDGE_ERROR",
                        "Unsupported judge type: " + problem.getJudgeType());
                return;
            }
if (!registeredJudge.supportsLanguage(language)) {
    setResult(submission, "LANGUAGE_NOT_SUPPORTED",
            "This problem does not support " + language);
    return;
}
            String runnerCode;

            try {
                runnerCode =
                        registeredJudge.generateRunnerCode(language);
            } catch (IllegalArgumentException e) {
                setResult(submission, "LANGUAGE_NOT_SUPPORTED",
                        e.getMessage());
                return;
            }

            for (TestCase testCase : testCases) {

                String actualOutput;

                try {
                    actualOutput = languageExecutionService.execute(
                            language,
                            submission.getCode(),
                            runnerCode,
                            testCase.getInput(),
                            3);
                } catch (IllegalStateException e) {
                    String message = e.getMessage() == null
                            ? "Execution failed"
                            : e.getMessage();

                    if (message.startsWith("COMPILE_ERROR:")) {
                        setResult(submission, "COMPILE_ERROR", message);
                    } else if (message.startsWith(
                            "TIME_LIMIT_EXCEEDED:")) {
                        setResult(submission, "TIME_LIMIT_EXCEEDED",
                                message);
                    } else if (message.startsWith("RUNTIME_ERROR:")) {
                        setResult(submission, "RUNTIME_ERROR", message);
                    } else {
                        setResult(submission, "JUDGE_ERROR", message);
                    }
                    return;
                }

                actualOutput = normalizeOutput(actualOutput);
                String expectedOutput =
                        normalizeOutput(testCase.getExpectedOutput());

                if (!actualOutput.equals(expectedOutput)) {
                    setResult(submission, "WRONG_ANSWER",
                            "Expected: " + expectedOutput
                                    + "\nActual: " + actualOutput);
                    return;
                }
            }

            setResult(submission, "ACCEPTED",
                    "All test cases passed");

        } catch (Exception e) {
            setResult(submission, "JUDGE_ERROR",
                    e.getMessage() != null
                            ? e.getMessage()
                            : "Unknown judge error");
        }
    }

    private void setResult(
            Submission submission,
            String status,
            String output) {

        submission.setStatus(status);
        submission.setOutput(output);

        if (submission.getId() != null) {
            updateRating(submission.getUser().getId(), status);
            submissionService.saveSubmission(submission);
        }
    }

    private void updateRating(Long userId, String status) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        int change = switch (status) {
            case "ACCEPTED" -> 50;
            case "WRONG_ANSWER", "TIME_LIMIT_EXCEEDED" -> -10;
            case "COMPILE_ERROR" -> -5;
            default -> 0;
        };

        user.setRating(Math.max(0, user.getRating() + change));
        userRepository.saveAndFlush(user);
    }

    private String normalizeOutput(String output) {
        if (output == null) {
            return "";
        }
        return output.trim().replaceAll("\\s+", "");
    }
}
