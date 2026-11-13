
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class BestTimeToBuyAndSellStockJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "BEST_TIME_STOCK";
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

                    int[] prices = new int[parts.length];

                    for (int i = 0; i < parts.length; i++) {
                        prices[i] = Integer.parseInt(parts[i].trim());
                    }

                    Solution solution = new Solution();
                    System.out.println(solution.maxProfit(prices));

                    sc.close();
                }
            }
            """;
    }
}