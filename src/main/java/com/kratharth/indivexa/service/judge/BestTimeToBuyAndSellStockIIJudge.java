
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class BestTimeToBuyAndSellStockIIJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "BEST_TIME_STOCK_II";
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

                    int[] prices;

                    if (input.isEmpty()) {
                        prices = new int[0];
                    } else {
                        String[] parts = input.split(",");
                        prices = new int[parts.length];

                        for (int i = 0; i < parts.length; i++) {
                            prices[i] = Integer.parseInt(parts[i].trim());
                        }
                    }

                    Solution solution = new Solution();
                    System.out.println(solution.maxProfit(prices));
                    sc.close();
                }
            }
            """;
    }
}
