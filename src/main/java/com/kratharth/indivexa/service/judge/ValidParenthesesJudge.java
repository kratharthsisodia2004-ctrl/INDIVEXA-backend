
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class ValidParenthesesJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "VALID_PARENTHESES";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                public static void main(String[] args) {

                    Scanner scanner = new Scanner(System.in);
                    String input = scanner.nextLine();

                    Solution solution = new Solution();
                    boolean result = solution.isValid(input);

                    System.out.println(result);
                }
            }
            """;
    }
}

