// LC: SORT LL
// https://leetcode.com/problems/sort-list/
public class SortLL {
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

    private ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private ListNode merge2sortedList(ListNode left, ListNode right) {
        ListNode i = left;
        ListNode j = right;
        ListNode prev = new ListNode(-1000001);
        ListNode dummy = prev;
        while (i != null && j != null) {
            if (i.val < j.val) {
                prev.next = i;
                prev = i;
                i = i.next;
            } else {
                prev.next = j;
                prev = j;
                j = j.next;
            }
        }
        if(i!=null) prev.next = i;
        if(j!=null) prev.next = j;
        return dummy.next;
    }

    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null)
            return head;
        ListNode middle = findMiddle(head);

        ListNode left = head;
        ListNode right = middle.next;

        middle.next = null; // separating two LL

        left = sortList(left);
        right = sortList(right);

        return merge2sortedList(left, right);

    }
}
