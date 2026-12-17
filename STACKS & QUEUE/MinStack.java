// LC: MIN STACK
// https://leetcode.com/problems/min-stack/

import java.util.Stack;

public class MinStack {
    Stack<Pair> s = new Stack<>();
    public MinStack() {
        
    }
    
    public void push(int value) {
        if(s.isEmpty()){
            s.push(new Pair(value, value));
        } else{
            s.push(new Pair(value, Math.min(value, s.peek().min)));
        }
    }
    
    public void pop() {
        s.pop();
    }
    
    public int top() {
        return s.peek().val;
    }
    
    public int getMin() {
        return s.peek().min;
    }
}
class Pair{
    int val;
    int min;
    Pair(int v , int m){
        val = v;
        min = m;
    }
}
