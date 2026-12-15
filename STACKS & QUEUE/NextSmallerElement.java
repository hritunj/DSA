// TUF: NEXT SMALLER ELEMENT
// https://takeuforward.org/practice/dsa/next-smaller-element

import java.util.Stack;

public class NextSmallerElement {
    public int[] nextSmallerElements(int[] arr) {
        Stack<Integer> s = new Stack<>();
        int n = arr.length;
        int[] res = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && s.peek()>arr[i]) {
                s.pop();
            }
            if(s.isEmpty()){
                res[i] = -1;
            } else{
                res[i] = s.peek();
            }
            s.push(arr[i]);
        }
        return res;
    }
}
