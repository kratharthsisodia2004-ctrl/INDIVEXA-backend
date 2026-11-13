
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class PalindromeNumberJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "PALINDROME_NUMBER";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                public static void main(String[] args) {

                    Scanner scanner = new Scanner(System.in);
                    int number = Integer.parseInt(
                            scanner.nextLine().trim()
                    );

                    Solution solution = new Solution();
                    boolean result = solution.isPalindrome(number);

                    System.out.println(result);
                }
            }
            """;
    }
}

