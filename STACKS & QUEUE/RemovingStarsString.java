// LC: REMOVING STARS FROM A STRING
// https://leetcode.com/problems/removing-stars-from-a-string/

import java.util.Stack;

public class RemovingStarsString {
     public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(st.isEmpty() && c=='*') continue;
            if(!st.isEmpty() && c=='*') {
                st.pop();
            } else{
                st.push(c);
            }
        }
        StringBuilder res = new StringBuilder();
        while (!st.isEmpty()) {
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}
