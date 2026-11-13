
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class MajorityElementJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "MAJORITY_ELEMENT";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {
                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    String input = sc.nextLine()
                                     .replace("[", "")
                                     .replace("]", "")
                                     .trim();

                    String[] parts = input.split(",");
                    int[] nums = new int[parts.length];

                    for (int i = 0; i < parts.length; i++) {
                        nums[i] = Integer.parseInt(parts[i].trim());
                    }

                    Solution solution = new Solution();
                    System.out.println(solution.majorityElement(nums));
                    sc.close();
                }
            }
            """;
    }
}
