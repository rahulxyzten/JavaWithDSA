package AdityaVerma.Backtracking.Leetcode.Medium;
// Problem
/*
39. Combination Sum

Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. You may return the combinations in any order.

The same number may be chosen from candidates an unlimited number of times. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

The test cases are generated such that the number of unique combinations that sum up to target is less than 150 combinations for the given input.

Example 1:

Input: candidates = [2,3,6,7], target = 7
Output: [[2,2,3],[7]]
Explanation:
2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
7 is a candidate, and 7 = 7.
These are the only two combinations.
Example 2:

Input: candidates = [2,3,5], target = 8
Output: [[2,2,2,2],[2,3,3],[3,5]]
Example 3:

Input: candidates = [2], target = 1
Output: []


Constraints:

1 <= candidates.length <= 30
2 <= candidates[i] <= 40
All elements of candidates are distinct.
1 <= target <= 40
 */

import java.util.ArrayList;
import java.util.List;

public class P3CombinationSum {
    public static void main(String[] args) {
        int[] candidates = {2, 3, 6, 7};
        int target = 7;
        System.out.println(combinationSum(candidates, target));
    }


    // Optimal Approach
    // T(C) = O(2^(n + amount))
    // S(C) = O(n + amount), recursive stack
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> op = new ArrayList<>();
        solve(0, candidates, target, op, result);
        return result;
    }

    public static void solve(int i, int[] candidates, int target, List<Integer> op, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(op));
            return;
        }
        if (target < 0 || i == candidates.length) return;

        // pick
        if (candidates[i] <= target) {
            op.add(candidates[i]);
            solve(i, candidates, target - candidates[i], op, result);
            // backtrack
            op.remove(op.size() - 1);
        }

        // not pick
        solve(i + 1, candidates, target, op, result);
    }


    // Optimal Approach (Based on CoinChange II concepts)
    // T(C) = O(2^(n + amount))
    // S(C) = O(n + amount), recursive stack
//    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
//        List<List<Integer>> result = new ArrayList<>();
//        List<Integer> op = new ArrayList<>();
//        solve(candidates.length, candidates, target, op, result);
//        return result;
//    }
//
//    public static void solve(int n, int[] candidates, int target, List<Integer> op, List<List<Integer>> result) {
//        if (target == 0) {
//            result.add(new ArrayList<>(op));
//            return;
//        }
//        if (target < 0 || n == 0) return;
//
//        solve(n - 1, candidates, target, op, result);
//
//        boolean peak = false;
//        if (candidates[n - 1] <= target) {
//            peak = true;
//            op.add(candidates[n - 1]);
//            solve(n, candidates, target - candidates[n - 1], op, result);
//        }
//        if (peak) op.remove(op.size() - 1);
//    }
}