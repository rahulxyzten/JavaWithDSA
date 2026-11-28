package AdityaVerma.Backtracking.Leetcode.Medium;
// Problem
/*
40. Combination Sum II

Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sum to target.

Each number in candidates may only be used once in the combination.

Note: The solution set must not contain duplicate combinations.



Example 1:

Input: candidates = [10,1,2,7,6,1,5], target = 8
Output:
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]
Example 2:

Input: candidates = [2,5,2,1,2], target = 5
Output:
[
[1,2,2],
[5]
]


Constraints:

1 <= candidates.length <= 100
1 <= candidates[i] <= 50
1 <= target <= 30
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P4CombinationSumII {
    public static void main(String[] args) {
//        int[] candidates = {10, 1, 2, 7, 6, 1, 5};
//        int target = 8;
        int[] candidates = {2, 5, 2, 1, 2};
        int target = 5;
        System.out.println(combinationSum2(candidates, target));
    }


    // Optimal Approach
    // T(C) = O(NlogN) + O(2^N * N) = O(2^N * N)
    // S(C) = O(N) {recursion stack} + O(N) {op} + O(2^N * N) {result}
    //      = O(2^N * N)
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> op = new ArrayList<>();
        solve(0, candidates, target, op, result);
        return result;
    }

    public static void solve(int start, int[] candidates, int target, List<Integer> op, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(op));
            return;
        }
        if (target < 0 || start == candidates.length) return;

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) continue;
            if (candidates[i] <= target) {
                op.add(candidates[i]);
                solve(i + 1, candidates, target - candidates[i], op, result);
                op.remove(op.size() - 1);
            }
        }
    }
}