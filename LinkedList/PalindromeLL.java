// LC: PALINDROME LINKED LIST
// https://leetcode.com/problems/palindrome-linked-list/description/

import java.util.*;

public class PalindromeLL {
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
    private ListNode reverse(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while (curr!=null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        // Approach 1 : TC: O(n) SC: O(n)

        // ListNode curr = head;
        // Stack<Integer> s = new Stack<>();
        // while (curr!=null) {
        // s.push(curr.val);
        // curr = curr.next;
        // }
        // curr = head;
        // while (!s.isEmpty() && curr!=null) {
        // if(s.pop() != curr.val) return false;
        // curr = curr.next;
        // }
        // return true;

        // better approach:  O(n) time, space: O(1)
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next!=null && fast.next.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newHead = reverse(slow.next);
        ListNode i = head;
        ListNode j = newHead; boolean res = true;
        while (j!=null) {
            if(j.val!= i.val) {
                res = false; break;
            }
            i=i.next;
            j=j.next;
        }
        reverse(newHead);
        return res;
    }
}
