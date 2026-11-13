
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class SingleNumberJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "SINGLE_NUMBER";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {
                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    String input = sc.nextLine().trim();

                    input = input.replace("[", "")
                                 .replace("]", "")
                                 .trim();

                    int[] nums;

                    if (input.isEmpty()) {
                        nums = new int[0];
                    } else {
                        String[] parts = input.split(",");
                        nums = new int[parts.length];

                        for (int i = 0; i < parts.length; i++) {
                            nums[i] = Integer.parseInt(parts[i].trim());
                        }
                    }

                    Solution solution = new Solution();
                    System.out.println(solution.singleNumber(nums));
                    sc.close();
                }
            }
            """;
    }
}
