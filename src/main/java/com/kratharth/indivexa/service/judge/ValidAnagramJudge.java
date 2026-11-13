
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class ValidAnagramJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "VALID_ANAGRAM";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);

                    String s = sc.nextLine();
                    String t = sc.nextLine();

                    Solution solution = new Solution();
                    boolean result = solution.isAnagram(s, t);

                    System.out.println(result);
                    sc.close();
                }
            }
            """;
    }
}