// LC: DIVIDE INTERVALS INTO MINIMUM NUMBER OF GROUPS
// https://leetcode.com/problems/divide-intervals-into-minimum-number-of-groups/

import java.util.*;

public class MinimumNumberOfGroups {
    public int minGroups(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] == b[0])
                return a[1] - b[1];
            return a[0] - b[0];
        });
        PriorityQueue<Integer> m = new PriorityQueue<>();
        int e1 = intervals[0][1];
        m.add(e1);
        for (int i = 1; i < n; i++) {
            int s2 = intervals[i][0];
            if(!m.isEmpty() && s2>m.peek()){
                m.poll();
            }
            m.add(intervals[i][1]);
        }
        return m.size();
    }
}
