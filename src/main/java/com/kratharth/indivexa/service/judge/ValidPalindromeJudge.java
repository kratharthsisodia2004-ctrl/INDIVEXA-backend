
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class ValidPalindromeJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "VALID_PALINDROME";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);

                    String s = sc.nextLine();

                    Solution solution = new Solution();
                    boolean result = solution.isPalindrome(s);

                    System.out.println(result);
                    sc.close();
                }
            }
            """;
    }
}
