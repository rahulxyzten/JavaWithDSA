package AdityaVerma.DynamicProgramming.T2LCS.LeetCode.Medium;
// Problem
/*
1143. Longest Common Subsequence

Given two strings text1 and text2, return the length of their longest common subsequence. If there is no common subsequence, return 0.

A subsequence of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

For example, "ace" is a subsequence of "abcde".
A common subsequence of two strings is a subsequence that is common to both strings.



Example 1:

Input: text1 = "abcde", text2 = "ace"
Output: 3
Explanation: The longest common subsequence is "ace" and its length is 3.
Example 2:

Input: text1 = "abc", text2 = "abc"
Output: 3
Explanation: The longest common subsequence is "abc" and its length is 3.
Example 3:

Input: text1 = "abc", text2 = "def"
Output: 0
Explanation: There is no such common subsequence, so the result is 0.


Constraints:

1 <= text1.length, text2.length <= 1000
text1 and text2 consist of only lowercase English characters.
 */

public class P1LongestCommonSubsequence {
    public static void main(String[] args) {
        String text1 = "abcde", text2 = "ace";
        System.out.println(longestCommonSubsequence(text1, text2));
    }

    // Optimal Approach (Top-Down Approach)
    // T(C) = O(n * m)
    // S(C) = O(n * m)
    public static int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        int[][] dp = new int[n + 1][m + 1];
        // Initialization is not required because int matrix default value is 0

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        return dp[n][m];
    }


    // Optimal Approach (Memoization Approach)
    // T(C) = O(n * m)
    // S(C) = O(n * m) + O(min(n,m)) {Recursive Stack}
//    public static int longestCommonSubsequence(String text1, String text2) {
//        int n = text1.length(), m = text2.length();
//        int[][] memo = new int[n + 1][m + 1];
//
//        for (int i = 0; i <= n; i++) {
//            for (int j = 0; j <= m; j++) {
//                memo[i][j] = -1;
//            }
//        }
//
//        return solve(text1, text2, text1.length(), text2.length(), memo);
//    }
//
//    public static int solve(String s1, String s2, int n, int m, int[][] memo) {
//        if (n == 0 || m == 0) return 0;
//        if (memo[n][m] != -1) return memo[n][m];
//
//        if (s1.charAt(n - 1) == s2.charAt(m - 1)) {
//            return memo[n][m] = 1 + solve(s1, s2, n - 1, m - 1, memo);
//        } else {
//            return memo[n][m] = Math.max(solve(s1, s2, n, m - 1, memo), solve(s1, s2, n - 1, m, memo));
//        }
//    }


    // Brute Force Approach {Recursive Approach}
    // T(C) = O(2^min(n,m))
    // S(C) = O(min(n,m)), Recursive Stack
//    public static int longestCommonSubsequence(String text1, String text2) {
//        return solve(text1, text2, text1.length(), text2.length());
//    }
//
//    public static int solve(String s1, String s2, int n, int m) {
//        if (n == 0 || m == 0) return 0;
//
//        if (s1.charAt(n - 1) == s2.charAt(m - 1)) return 1 + solve(s1, s2, n - 1, m - 1);
//        else return Math.max(solve(s1, s2, n, m - 1), solve(s1, s2, n - 1, m));
//    }
}