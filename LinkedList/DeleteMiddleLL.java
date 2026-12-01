// LC: DELETE MIDDLE OF LL 
// https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
public class DeleteMiddleLL {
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

    public ListNode deleteMiddle(ListNode head) {
        if(head.next==null) return null;
        ListNode slow = head;
        ListNode fast = head;
        ListNode p = null; // prev of slow pointer
        while (fast!=null && fast.next!=null) {
            p = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        p.next = p.next.next;
        return head;
    }

}
