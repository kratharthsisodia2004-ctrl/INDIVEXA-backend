
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class MergeTwoSortedListsJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "MERGE_TWO_SORTED_LISTS";
    }

    @Override
    public String generateRunnerCode() {
        return """
            import java.util.Scanner;

            class ListNode {
                int val;
                ListNode next;

                ListNode(int val) {
                    this.val = val;
                }
            }

            public class Runner {

                static ListNode buildList(String line) {
                    line = line.trim();

                    if (line.isEmpty() || line.equals("[]")) {
                        return null;
                    }

                    line = line.replace("[", "")
                               .replace("]", "").trim();

                    if (line.isEmpty()) {
                        return null;
                    }

                    String[] parts = line.split(",");
                    ListNode dummy = new ListNode(0);
                    ListNode current = dummy;

                    for (String part : parts) {
                        current.next =
                            new ListNode(Integer.parseInt(part.trim()));
                        current = current.next;
                    }

                    return dummy.next;
                }

                static void printList(ListNode head) {
                    StringBuilder result = new StringBuilder();

                    while (head != null) {
                        if (result.length() > 0) {
                            result.append(",");
                        }

                        result.append(head.val);
                        head = head.next;
                    }

                    System.out.println(result);
                }

                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);

                    ListNode list1 = buildList(sc.nextLine());
                    ListNode list2 = buildList(sc.nextLine());

                    Solution solution = new Solution();
                    ListNode merged =
                        solution.mergeTwoLists(list1, list2);

                    printList(merged);
                    sc.close();
                }
            }
            """;
    }
}