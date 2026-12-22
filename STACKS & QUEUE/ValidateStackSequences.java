// LC: VALIDATE STACK SEQUENCES
// https://leetcode.com/problems/validate-stack-sequences/
import java.util.*;
public class ValidateStackSequences {
     public boolean validateStackSequences(int[] pushed, int[] popped) {
            int n = pushed.length;
            int pop_index = 0 , push_index =0 ;
            // Stack<Integer> st = new Stack<>();
            for(int i=0;i<n;i++){
              push_index = i;
              while (push_index>=0 && pop_index<n&& popped[pop_index] == pushed[push_index]) {
                    pushed[push_index] = -1;
                    pop_index++;
                    push_index--;
                    while(push_index>=0 && pushed[push_index] == -1) push_index--;
              }
            }
            return pop_index == n;
    }
}
