// LEETCODE 1047 REMOVE ALL ADJACENT DUPLICATES
// https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
import java.util.*;
public class RemoveAdjacentDuplicates {
    public String removeDuplicates(String s) {
       Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i=n-1; i>=0;i--){
            char c = s.charAt(i);
            if(!st.isEmpty() && st.peek()==c){
                st.pop();
            } else{
                st.push(c);
            }
        }
        StringBuilder res = new StringBuilder();
        while(!st.isEmpty()) res.append(st.pop());
        return res.toString();
    }
}
