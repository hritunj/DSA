
// LC: SLIDING WINDOW MAXIMUM
// https://leetcode.com/problems/sliding-window-maximum/
import java.util.*;

public class SlidingWindowMax {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.getFirst() <= i - k)
                dq.pollFirst();
            while (!dq.isEmpty() && nums[dq.getLast()] <= nums[i])
                dq.pollLast();
            dq.push(i);
            if (i >= k - 1)
                res.add(nums[dq.getFirst()]);
        }
        return res.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}
