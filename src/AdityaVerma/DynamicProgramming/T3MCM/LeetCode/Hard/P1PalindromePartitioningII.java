package AdityaVerma.DynamicProgramming.T3MCM.LeetCode.Hard;
// Problem
/*
132. Palindrome Partitioning II

Given a string s, partition s such that every substring of the partition is a palindrome.

Return the minimum cuts needed for a palindrome partitioning of s.

Example 1:
Input: s = "aab"
Output: 1
Explanation: The palindrome partitioning ["aa","b"] could be produced using 1 cut.

Example 2:
Input: s = "a"
Output: 0

Example 3:
Input: s = "ab"
Output: 1


Constraints:
1 <= s.length <= 2000
s consists of lowercase English letters only.
 */

public class P1PalindromePartitioningII {
    public static void main(String[] args) {
        String s = "nitin";
        System.out.println(minCut(s));
    }

    // Optimal Approach (Top-Down Approach)
    // Because the below Optimal Approach not passed all the Test cases


    // Optimal Approach (Memoized Approach)
    // T(C) = O(n * n) + O(n * n * n) == O(n^3)
    // S(C) = O(n * n) + O(n), {Recursive Stack) == O(n^2)
    public static int minCut(String s) {
        int n = s.length();
        int[][] memo = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j] = -1;
            }
        }

        return solve(s, 0, n - 1, memo);
    }

    // Most Optimized
    public static int solve(String s, int i, int j, int[][] memo) {
        if (i >= j || isPalindrome(s, i, j)) return 0;
        if (memo[i][j] != -1) return memo[i][j];

        int ans = Integer.MAX_VALUE;
        for (int k = i; k <= j - 1; k++) {
            int leftCost = 0;
            if (memo[i][k] != -1) leftCost = memo[i][k];
            else {
                leftCost = solve(s, i, k, memo);
                memo[i][k] = leftCost;
            }

            int rightCost = 0;
            if (memo[k + 1][j] != -1) rightCost = memo[k + 1][j];
            else {
                rightCost = solve(s, k + 1, j, memo);
                memo[k + 1][j] = rightCost;
            }

            int tempAns = 1 + leftCost + rightCost;
            ans = Math.min(ans, tempAns);
        }

        return memo[i][j] = ans;
    }

    // Optimal Approach
//    public static int solve(String s, int i, int j, int[][] memo) {
//        if (i >= j || isPalindrome(s, i, j)) return 0;
//        if (memo[i][j] != -1) return memo[i][j];
//
//        int ans = Integer.MAX_VALUE;
//        for (int k = i; k <= j - 1; k++) {
//            int tempAns = solve(s, i, k, memo) + solve(s, k + 1, j, memo) + 1;
//            ans = Math.min(ans, tempAns);
//        }
//
//        return memo[i][j] = ans;
//    }


    // Brute Force Approach (Recursive Approach)
    // T(C) = O(2^n * n)
    // S(C) = O(n), {Recursive Stack)
//    public static int minCut(String s) {
//        return solve(s, 0, s.length() - 1);
//    }
//
//    public static int solve(String s, int i, int j) {
//        if (i >= j || isPalindrome(s, i, j)) return 0;
//
//        int ans = Integer.MAX_VALUE;
//        for (int k = i; k <= j - 1; k++) {
//            int tempAns = solve(s, i, k) + solve(s, k + 1, j) + 1;
//            ans = Math.min(ans, tempAns);
//        }
//
//        return ans;
//    }

    public static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }

        return true;
    }
}
