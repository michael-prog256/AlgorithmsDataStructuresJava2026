package org.example;
import java.util.Collections;
import java.util.LinkedList;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Demonstrates merging sorted lists using custom {@link ListNode} / {@link Solution}
 * and standard {@link LinkedList} with {@link Collections}.
 */
public class Main {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Example 1: list1 = [1, 2, 4], list2 = [1, 3, 4] -> [1, 1, 2, 3, 4, 4]
        ListNode example1List1 = buildList(new int[]{1, 2, 4});
        ListNode example1List2 = buildList(new int[]{1, 3, 4});
        ListNode mergedExample1 = solution.mergeTwoLists(example1List1, example1List2);
        System.out.println("Example 1 result: " + formatList(mergedExample1));

        // Example 2: list1 = [], list2 = [] -> []
        ListNode example2List1 = buildList(new int[]{});
        ListNode example2List2 = buildList(new int[]{});
        ListNode mergedExample2 = solution.mergeTwoLists(example2List1, example2List2);
        System.out.println("Example 2 result: " + formatList(mergedExample2));

        // Example 3: list1 = [], list2 = [0] -> [0]
        ListNode example3List1 = buildList(new int[]{});
        ListNode example3List2 = buildList(new int[]{0});
        ListNode mergedExample3 = solution.mergeTwoLists(example3List1, example3List2);
        System.out.println("Example 3 result: " + formatList(mergedExample3));



        // Виконання завдання через стандартні java.util.LinkedList та Collections
        System.out.println("\n--- Using java.util.LinkedList and Collections ---");
        LinkedList<Integer> stdList1 = new LinkedList<>();
        Collections.addAll(stdList1, 1, 2, 4);

        LinkedList<Integer> stdList2 = new LinkedList<>();
        Collections.addAll(stdList2, 1, 3, 4);

        LinkedList<Integer> mergedStdList = mergeStandardLinkedLists(stdList1, stdList2);
        System.out.println("Standard LinkedList merged & sorted: " + mergedStdList);
    }

    private static LinkedList<Integer> mergeStandardLinkedLists(
            LinkedList<Integer> first,
            LinkedList<Integer> second
    ) {
        LinkedList<Integer> result = new LinkedList<>();
        result.addAll(first);
        result.addAll(second);
        Collections.sort(result);
        return result;
    }


    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode();
        ListNode current = dummy;

        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }

        return dummy.next;
    }

    private static String formatList(ListNode head) {
        StringBuilder builder = new StringBuilder("[");
        ListNode current = head;

        while (current != null) {
            builder.append(current.val);
            if (current.next != null) {
                builder.append(", ");
            }
            current = current.next;
        }

        builder.append("]");
        return builder.toString();
    }
}