//LC : DELETE NODE IN A LL
// https://leetcode.com/problems/delete-node-in-a-linked-list/description/
public class DeleteNodeLL { 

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
    
    public void deleteNode(ListNode node) {
        ListNode curr = node; 
        while(curr!=null){
            ListNode p = curr.next;  
            curr.val = p.val;
            if(p.next == null){
                curr.next= null; 
            } 
            curr = curr.next; 
        } 
    }
}