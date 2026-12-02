package AdityaVerma.DynamicProgramming.T2LCS.LeetCode.Easy;
// Problem
/*
392. Is Subsequence

Given two strings s and t, return true if s is a subsequence of t, or false otherwise.

A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).



Example 1:

Input: s = "abc", t = "ahbgdc"
Output: true
Example 2:

Input: s = "axc", t = "ahbgdc"
Output: false


Constraints:

0 <= s.length <= 100
0 <= t.length <= 104
s and t consist only of lowercase English letters.


Follow up: Suppose there are lots of incoming s, say s1, s2, ..., sk where k >= 109, and you want to check one by one to see if t has its subsequence. In this scenario, how would you change your code?
 */


public class P1IsSubsequence {
    public static void main(String[] args) {
//        String a = "AXY", b = "ADXCPY";
        String a = "abc", b = "ahbgdc";
        System.out.println(isSubsequence(a, b));
    }


    // Optimal Approach (Top-Down Approach)
    // T(C) = O(n * m)
    // S(C) = O(n * m)
    public static boolean isSubsequence(String s, String t) {
        if (s.isEmpty() && t.isEmpty()) return true;
        if (t.isEmpty()) return false;
        int n = s.length(), m = t.length();
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        return dp[n][m] == n;
    }
}