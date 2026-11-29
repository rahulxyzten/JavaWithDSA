package AdityaVerma.Backtracking.Leetcode.Medium;
// Problem
/*
216. Combination Sum III

Find all valid combinations of k numbers that sum up to n such that the following conditions are true:

Only numbers 1 through 9 are used.
Each number is used at most once.
Return a list of all possible valid combinations. The list must not contain the same combination twice, and the combinations may be returned in any order.

Example 1:

Input: k = 3, n = 7
Output: [[1,2,4]]
Explanation:
1 + 2 + 4 = 7
There are no other valid combinations.
Example 2:

Input: k = 3, n = 9
Output: [[1,2,6],[1,3,5],[2,3,4]]
Explanation:
1 + 2 + 6 = 9
1 + 3 + 5 = 9
2 + 3 + 4 = 9
There are no other valid combinations.
Example 3:

Input: k = 4, n = 1
Output: []
Explanation: There are no valid combinations.
Using 4 different numbers in the range [1,9], the smallest sum we can get is 1+2+3+4 = 10 and since 10 > 1, there are no valid combination.


Constraints:
2 <= k <= 9
1 <= n <= 60
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P5CombinationSumIII {
    public static void main(String[] args) {
        int k = 3, n = 7;
        System.out.println(combinationSum3(k, n));
    }


    // Optimal Approach
    // T(C) = O(C(9,k) * k)
    //      = possible combinations of choosing k numbers from 1...9 * work done by node (copying op to result)
    // S(C) = O(R * k) {result, R = number of valid combinations} + O(k) {recursion stack} + O(k) {op} == O(R * K)
    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> op = new ArrayList<>();
        solve(0, k, n, op, result);
        return result;
    }

    public static void solve(int length, int k, int target, List<Integer> op, List<List<Integer>> result) {
        if (target == 0 && length == k) {
            result.add(new ArrayList<>(op));
            return;
        }
        if (target < 0 || length == k) return;

        for (int i = 1; i <= 9; i++) {
            if (i > target) break; // i.e if (i <= target) then okay
            if (op.size() == 0 || i > op.get(op.size() - 1)) {
                op.add(i);
                solve(length + 1, k, target - i, op, result);
                op.remove(op.size() - 1);
            }
        }
    }


    /* Another Type */
//    public static List<List<Integer>> combinationSum3(int k, int n) {
//        List<List<Integer>> result = new ArrayList<>();
//        List<Integer> op = new ArrayList<>();
//        solve(1, k, n, op, result);
//        return result;
//    }
//
//    public static void solve(int num, int k, int target, List<Integer> op, List<List<Integer>> result) {
//        if (target == 0 && k == 0) {
//            result.add(new ArrayList<>(op));
//            return;
//        }
//        if (target < 0 || k == 0) return;
//
//        for (int i = num; i <= 9; i++) {
//            if (i <= target) {
//                op.add(i);
//                solve(i + 1, k - 1, target - i, op, result);
//                op.remove(op.size() - 1);
//            }
//        }
//    }
}