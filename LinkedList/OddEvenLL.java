// LC: ODD EVEN LINKED LIST
// https://leetcode.com/problems/odd-even-linked-list/
public class OddEvenLL {
    static class ListNode {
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

    public static ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null)
            return head;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (odd != null && even != null && odd.next != null) {

            odd.next = even.next;
            even.next = odd.next == null ? null : odd.next.next;
            even = even.next;
            if (odd.next == null)
                break;
            odd = odd.next;
        }
        odd.next = evenHead;
        return head;
    }

}
