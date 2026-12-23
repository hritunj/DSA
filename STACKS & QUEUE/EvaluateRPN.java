// LC: EVALUATE RPN
// https://leetcode.com/problems/evaluate-reverse-polish-notation

import java.util.*;

public class EvaluateRPN {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < tokens.length; i++) {
            if (!tokens[i].equals("+") &&
                    !tokens[i].equals("-") &&
                    !tokens[i].equals("*") &&
                    !tokens[i].equals("/")) {
                st.push(Integer.parseInt(tokens[i]));
            }
            if (tokens[i].equals("+")) {
                int a = st.pop();
                int b = st.pop();
                st.push(a + b);
            }
            if (tokens[i].equals("-")) {
                int a = st.pop();
                int b = st.pop();
                st.push(b - a);
            }
            if (tokens[i].equals("*")) {
                int a = st.pop();
                int b = st.pop();
                st.push(a * b);
            }
            if (tokens[i].equals("/")) {
                int a = st.pop();
                int b = st.pop();
                st.push(b / a);
            }
        }
        return st.peek();
    }
}
