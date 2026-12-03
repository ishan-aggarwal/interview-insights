package com.interviewinsights.learn_dsa.advanced.module1.c03;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * # 11. Insert and Merge Interval
 * <p>
 * ## Problem statement
 * <p>
 * Given a sorted list of non-overlapping intervals, insert a new interval and
 * merge it with any intervals that overlap. Return the resulting list of
 * sorted, non-overlapping intervals.
 * <p>
 * The intervals are initially sorted by their start time. Two intervals
 * overlap when the start time of one interval is less than or equal to the end
 * time of the other interval.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  intervals = [[4, 7], [10, 14], [16, 19], [21, 24], [27, 30]],
 *         newInterval = [12, 22]
 *
 * Output: [[4, 7], [10, 24], [27, 30]]
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 0 <= intervals.length <= 10^5}
 * - Each interval contains exactly two integers: start time and end time.
 * - {@code start time <= end time} for every interval.
 * - Intervals are sorted by start time and do not overlap initially.
 * - The new interval contains exactly two integers and has a valid range.
 * <p>
 * ## Expected result
 * <p>
 * Return all intervals after inserting the new interval and merging every
 * overlapping interval.
 * <p>
 * ## Key insights
 * <p>
 * - Because the existing intervals are sorted and non-overlapping, every
 *   interval before the first possible overlap can be copied directly.
 * - An interval overlaps the current merged interval when its start is less
 *   than or equal to the current end. In that case, extend the current end to
 *   the larger of the two end points.
 * - Once an interval starts after the current end, the merged interval is
 *   complete. The current interval and all later intervals can be appended in
 *   order without further comparisons.
 * - The merged interval must also be added after the loop because it may reach
 *   the end of the input, including the empty-input case.
 * <p>
 * ## Complexity
 * <p>
 * Time: {@code O(N)}. The main loop visits each interval once. If the new
 * interval belongs before an existing interval, the remaining intervals are
 * copied once, so the total work is still linear.
 * <p>
 * Space: {@code O(N)} for the returned list. The auxiliary space excluding the
 * output is {@code O(1)}.
 */
public class _011_InsertAndMergeInterval {

    private static int[][] insertInterval(int[][] intervals, int[] newInterval) {
        int s = newInterval[0];
        int e = newInterval[1];

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {
            int cs = intervals[i][0];
            int ce = intervals[i][1];

            if (e < cs) {
                result.add(new int[] {s, e});
                for (int j = i; j < intervals.length; j++) {
                    result.add(intervals[j]);
                }
                return result.toArray(new int[0][]);
            } else if (s > ce) {
                result.add(intervals[i]);
            } else {
                s = Math.min(s, cs);
                e = Math.max(e, ce);
            }
        }
        // Handles insertion at the end, full overlap, and empty input.
        result.add(new int[]{s, e});

        return result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{4, 7}, {10, 14}, {16, 19}, {21, 24}, {27, 30}};
        int[] newInterval = {12, 22};

        System.out.println(Arrays.deepToString(insertInterval(intervals, newInterval)));
        // Expected output: [[4, 7], [10, 24], [27, 30]]
    }
}
