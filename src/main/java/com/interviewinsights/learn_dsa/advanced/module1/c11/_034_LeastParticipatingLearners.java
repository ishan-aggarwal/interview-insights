package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.*;

/**
 * # 34. Least Participating Learners
 * <p>
 * Given a list of learner IDs where each occurrence represents one contest
 * attempt, return all learner IDs with the minimum participation count.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  learnerIds = [101, 102, 103, 101, 102, 101, 104, 105, 106, 105, 105]
 * Output: [103, 104, 106]
 *
 * Explanation: Learners 103, 104, and 106 each participated once, which is
 * the minimum frequency.
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - The input contains at least one learner ID.
 * - A learner ID may appear multiple times.
 * - Return every learner with the minimum frequency.
 * - Preserve the order of first appearance in the input.
 * <p>
 * ## Review findings
 * <p>
 * The current solution is not correct for all inputs:
 * <p>
 * - {@code minFreq} is updated while frequencies are still being built. For
 *   {@code [1, 1, 2, 2]}, it remains {@code 1}, even though the final minimum
 *   frequency is {@code 2}.
 * - Iterating over a {@code HashMap} does not guarantee first-appearance
 *   order, so the required output order is not guaranteed.
 *
 * The original solution is intentionally left unchanged.
 * <p>
 * ## Key insights
 * <p>
 * - First build the complete frequency map; the minimum must be calculated
 *   from final frequencies, not intermediate counts.
 * - After finding the minimum, scan the original input from left to right and
 *   emit each qualifying learner only once to preserve first appearance order.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average for frequency counting and ordered selection.
 * Space: {@code O(U)} for {@code U} distinct learners, plus output space.
 */
public class _034_LeastParticipatingLearners {

    private static Integer[] findLeastParticipatingLearners(int[] learnerIds) {

        int minFreq = Integer.MAX_VALUE;
        Map<Integer, Integer> learnersMap = new HashMap<>();
        for (int id : learnerIds) {
            // Build the final participation frequency for each learner.
            learnersMap.put(id, learnersMap.getOrDefault(id, 0) + 1);
            int count = learnersMap.get(id);

            // This tracks an intermediate count, not necessarily the final
            // minimum. The minimum must be computed after this loop.
            minFreq = Math.min(minFreq, count);
        }

        List<Integer> result = new ArrayList<>();
        // HashMap iteration order is unspecified, so this does not guarantee
        // the required first-appearance order.
        for (Map.Entry<Integer, Integer> entry : learnersMap.entrySet()) {
            if (entry.getValue() == minFreq){
                result.add(entry.getKey());
            }
        }

        return result.toArray(new Integer[0]);
    }

    public static void main(String[] args) {
        int[] learnerIds = {101, 102, 103, 101, 102, 101, 104, 105, 106, 105, 105};

        // Implement findLeastParticipatingLearners, then uncomment the call.
        // Expected output: [103, 104, 106]
        System.out.println(Arrays.toString(findLeastParticipatingLearners(learnerIds)));
    }
}
