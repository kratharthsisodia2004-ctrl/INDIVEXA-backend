
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class ClimbingStairsJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "CLIMBING_STAIRS";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.Scanner;

            public class Runner {
                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    int n = sc.nextInt();

                    Solution solution = new Solution();
                    System.out.println(solution.climbStairs(n));

                    sc.close();
                }
            }
            """;
    }
}
