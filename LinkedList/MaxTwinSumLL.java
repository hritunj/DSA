// LC: MAXIMUM TWIN SUM IN A LL
// https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/
public class MaxTwinSumLL {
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

    private ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next!=null && fast.next.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newHead = reverse(slow.next);
        ListNode i = head;
        ListNode j = newHead;
        int res = Integer.MIN_VALUE;
        while (j!=null) {
            res = Math.max(res, i.val + j.val);
            i = i.next;
            j = j.next;
        }
        return res;
    }
}
