
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class ContainsDuplicateJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "CONTAINS_DUPLICATE";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);

                    String line = sc.nextLine().trim();
                    line = line.replace("[", "").replace("]", "");

                    int[] nums;

                    if (line.isEmpty()) {
                        nums = new int[0];
                    } else {
                        String[] parts = line.split(",");
                        nums = new int[parts.length];

                        for (int i = 0; i < parts.length; i++) {
                            nums[i] = Integer.parseInt(parts[i].trim());
                        }
                    }

                    Solution solution = new Solution();
                    boolean result = solution.containsDuplicate(nums);

                    System.out.println(result);
                    sc.close();
                }
            }
            """;
    }
}
