// LC: MERGE TWO SORTED LISTS
// https://leetcode.com/problems/merge-two-sorted-lists/

public class MergeTwoSortedLists {
    class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode i = list1;
        ListNode j = list2;
        ListNode prev = new ListNode(-101);
        ListNode dummy = prev; 
        while (i != null && j != null) {
            ListNode i_next = i.next;
            ListNode j_next = j.next;
            if (i.val < j.val) {
                prev.next = i;
                prev = i;
                i = i_next;
            } else {
                prev.next = j;
                prev = j;
                j = j_next;
            }
        }
        while (i != null) {
            ListNode i_next = i.next;
            prev.next = i;
            prev = i;
            i = i_next;
        }
        while (j!=null) {
            ListNode j_next = j.next;
            prev.next= j;
            prev = j;
            j = j_next;
        }
        return dummy.next;
    }
}
