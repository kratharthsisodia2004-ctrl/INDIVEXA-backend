
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class LongestCommonPrefixJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "LONGEST_COMMON_PREFIX";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                static String[] parseStrings(String line) {
                    line = line.trim();

                    if (line.length() < 2 ||
                        line.charAt(0) != '[' ||
                        line.charAt(line.length() - 1) != ']') {
                        throw new IllegalArgumentException(
                            "Expected an array of quoted strings"
                        );
                    }

                    List<String> result = new ArrayList<>();
                    int i = 1;
                    int end = line.length() - 1;

                    while (i < end) {
                        while (i < end &&
                               (Character.isWhitespace(line.charAt(i)) ||
                                line.charAt(i) == ',')) {
                            i++;
                        }

                        if (i >= end) {
                            break;
                        }

                        if (line.charAt(i) != '"') {
                            throw new IllegalArgumentException(
                                "Expected a quoted string"
                            );
                        }

                        i++;
                        StringBuilder value = new StringBuilder();

                        while (i < end && line.charAt(i) != '"') {
                            char c = line.charAt(i++);

                            if (c == '\\\\' && i < end) {
                                char next = line.charAt(i++);
                                switch (next) {
                                    case '"' -> value.append('"');
                                    case '\\\\' -> value.append('\\\\');
                                    case 'n' -> value.append('\\n');
                                    case 't' -> value.append('\\t');
                                    case 'r' -> value.append('\\r');
                                    default -> {
                                        value.append('\\\\');
                                        value.append(next);
                                    }
                                }
                            } else {
                                value.append(c);
                            }
                        }

                        if (i >= end || line.charAt(i) != '"') {
                            throw new IllegalArgumentException(
                                "Unterminated string"
                            );
                        }

                        i++;
                        result.add(value.toString());

                        while (i < end &&
                               Character.isWhitespace(line.charAt(i))) {
                            i++;
                        }

                        if (i < end && line.charAt(i) != ',') {
                            throw new IllegalArgumentException(
                                "Expected a comma between strings"
                            );
                        }
                    }

                    return result.toArray(new String[0]);
                }

                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    String line = sc.nextLine();

                    String[] strs = parseStrings(line);

                    Solution solution = new Solution();
                    System.out.println(
                        solution.longestCommonPrefix(strs)
                    );

                    sc.close();
                }
            }
            """;
    }
}