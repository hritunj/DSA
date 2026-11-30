// LC: REMOVE NTH NODE FROM END OF LL 
// https://leetcode.com/problems/remove-nth-node-from-end-of-list/
public class RemoveNthNodeFromEnd {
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

      public ListNode removeNthFromEnd(ListNode head, int n) {
        if(n==1) return head.next; 
        int len = 1; 
        ListNode curr =head;
        while (curr!=null) {
            len++ ;
            curr = curr.next; 
        }
        int k = len-n+1; 
        curr = head;
        int i=1; 
        while (curr!=null) {
            if(i==k-1){
                curr.next = curr.next.next;
                break;
            }
            i++;
        }
        // return head;
    }
}
