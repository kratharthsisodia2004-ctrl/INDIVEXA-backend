
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class BinarySearchJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "BINARY_SEARCH";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.*;

            public class Runner {

                public static void main(String[] args) {

                    Scanner scanner = new Scanner(System.in);

                    String input = scanner.nextLine();
                    int target = Integer.parseInt(scanner.nextLine().trim());

                    input = input.replace("[", "")
                                 .replace("]", "")
                                 .trim();

                    String[] parts = input.split(",");
                    int[] nums = new int[parts.length];

                    for (int i = 0; i < parts.length; i++) {
                        nums[i] = Integer.parseInt(parts[i].trim());
                    }

                    Solution solution = new Solution();
                    int result = solution.binarySearch(nums, target);

                    System.out.println(result);
                }
            }
            """;
    }
}

