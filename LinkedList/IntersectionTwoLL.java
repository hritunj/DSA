// LC: INTERSECTION OF TWO LINKED LISTS
// https://leetcode.com/problems/intersection-of-two-linked-lists/

import java.util.HashMap;

public class IntersectionTwoLL {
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
      public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        if(headA == null || headB==null) return null;
        ListNode t1 = headA;
        ListNode t2 = headB;
        while (t1!=t2) {
            if(t1.next==null && t2.next==null) return null;
            
            t1 = t1.next == null ? headB : t1.next;
            t2 = t2.next == null ? headA : t2.next;
        }
        return t1;


        // length based approach 

        // ListNode temp1 = headA;
        // ListNode temp2 = headB; 
        // int n =0 , m =0;
        // while (temp1!=null) {
        //     n++;
        //     temp1 = temp1.next;
        // }
        // while (temp2!=null) {
        //     m++;
        //     temp2 = temp2.next;
        // }
        // int diff = Math.abs(n-m);
        // ListNode t = n>m ? headA : headB; // t is the pointer for larger LL and t2 is the pointer for smaller LL
        // ListNode t2 = n>m ? headB : headA;
        // int i = 0;
        // while (t!=null && i<diff) {
        //     t = t.next;
        //     i++;
        // }
        // while (t!=t2) {
        //     t = t.next;
        //     t2 = t2.next;
        // }
        // return t;


        // brute force: TC: O(n+m) SC: O(n) // worst case tc: O(nlogn + mlogn) cause of hashmap operations  

        // ListNode temp1 = headA;
        // ListNode temp2 = headB;
        // HashMap<ListNode, Boolean> m = new HashMap<>();
        // while (temp1!=null) {
        //     m.put(temp1, true);
        //     temp1 = temp1.next;
        // }
        // while (temp2!=null) {
        //     if(m.containsKey(temp2)) return temp2;
        //     temp2=temp2.next;
        // }
        // return null;
    }
}
