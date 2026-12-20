// LC : SCORE OF PARANTHESIS
// https://leetcode.com/problems/score-of-parentheses/description/
import java.util.*;
public class ScoreOfParanthesis {
     public int scoreOfParentheses(String s) {
        int depth = 0 , res =0 ; char prev = '(';
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c=='('){
                depth++;
            } else{
                depth--;
                if(prev=='('){
                    res += (int) Math.pow(2, depth);
                }
            }
            prev = c;
        }
        return res;



    //    int n = s.length(); int score = 0;
    //    Stack<Integer> st = new Stack<>();
    //    for(int i=0;i<n;i++){
    //         char c = s.charAt(i);
    //         if(c=='('){
    //             st.push(score);
    //             score=0;
    //         } else{
    //             score = st.pop() + Math.max(2*score, 1);
    //         }
    //    }
    //    return score;
    }
}
