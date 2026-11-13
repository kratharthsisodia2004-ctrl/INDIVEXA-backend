
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class ReverseIntegerJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "REVERSE_INTEGER";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.Scanner;

            public class Runner {
                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    int x = sc.nextInt();

                    Solution solution = new Solution();
                    System.out.println(solution.reverse(x));

                    sc.close();
                }
            }
            """;
    }
}
