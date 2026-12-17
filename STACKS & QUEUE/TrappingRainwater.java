// LC: TRAPPING RAINWATER
// https://leetcode.com/problems/trapping-rain-water/description/
public class TrappingRainwater {
    public int trap(int[] height) {
        int n = height.length; // time: O(n) space: O(1) (approach-2)
        int res = 0 , leftMax = height[0] , rightMax = height[n-1] , i = 0 , j = n-1;
        while (i<j) {
            if(height[i]<=height[j]){
                if(leftMax > height[i]){
                    res+=leftMax-height[i];
                } else{
                    leftMax = height[i];
                }
                i++;
            }else{
                if(rightMax>height[j]){
                    res+=rightMax-height[j];
                } else{
                    rightMax=height[j];
                }
                j--;
            }
        }
        return res;

        // Approach 1: time: O(n)  space: O(n)

        // int n = height.length;
        // int[] suffixMax = new int[n];
        // suffixMax[n-1] = height[n-1];
        // for(int i=n-2; i>=0;i--) suffixMax[i] = Math.max(suffixMax[i+1], height[i]);
        // int leftMax = height[0];
        // int res =0 ;
        // for(int i=1;i<n;i++){
        //     leftMax = Math.max(leftMax, height[i]);
        //     int rightMax = suffixMax[i];
        //     if(height[i] < leftMax && height[i] < rightMax) res+= Math.min(leftMax, rightMax) - height[i];
        // }
        // return res;
    }
}
