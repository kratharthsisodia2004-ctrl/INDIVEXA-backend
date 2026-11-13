
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class LinkedListCycleJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "LINKED_LIST_CYCLE";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.Scanner;
            import java.util.ArrayList;
            import java.util.List;

            class ListNode {
                int val;
                ListNode next;

                ListNode(int val) {
                    this.val = val;
                }
            }

            public class Runner {

                static ListNode buildList(String line, int pos) {
                    if (line == null || line.trim().isEmpty()) {
                        return null;
                    }

                    line = line.replace("[", "").replace("]", "").trim();
                    String[] parts = line.split(",");
                    List<ListNode> nodes = new ArrayList<>();

                    for (String part : parts) {
                        nodes.add(new ListNode(Integer.parseInt(part.trim())));
                    }

                    for (int i = 0; i < nodes.size() - 1; i++) {
                        nodes.get(i).next = nodes.get(i + 1);
                    }

                    if (pos >= 0 && pos < nodes.size()) {
                        nodes.get(nodes.size() - 1).next = nodes.get(pos);
                    }

                    return nodes.get(0);
                }

                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);

                    String line = sc.hasNextLine() ? sc.nextLine() : "";
                    String posLine = sc.hasNextLine() ? sc.nextLine().trim() : "-1";
                    int pos = posLine.isEmpty() ? -1 : Integer.parseInt(posLine);

                    ListNode head = buildList(line, pos);
                    Solution solution = new Solution();

                    System.out.println(solution.hasCycle(head));
                    sc.close();
                }
            }
            """;
    }
}