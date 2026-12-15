// LC: FINAL PRICE WITH DISCOUNT
// https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/description/

import java.util.Stack;

public class FinalPriceDiscount {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> s = new Stack<>();
        int n = prices.length;
        int[] res = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && s.peek()>prices[i]) {
                s.pop();
            }
            if(s.isEmpty()){
                res[i] = prices[i];
            } else{
                res[i] = prices[i] - s.peek();
            }
            s.push(prices[i]);
        }
        return res;
    }
}
