
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class MaximumSubarrayJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "MAXIMUM_SUBARRAY";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.Scanner;

            public class Runner {
                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);

                    String line = sc.nextLine().trim();
                    String[] parts = line.replace("[", "")
                                          .replace("]", "")
                                          .split(",");

                    int[] nums = new int[parts.length];

                    for (int i = 0; i < parts.length; i++) {
                        nums[i] = Integer.parseInt(parts[i].trim());
                    }

                    Solution solution = new Solution();
                    System.out.println(solution.maxSubArray(nums));

                    sc.close();
                }
            }
            """;
    }
}

