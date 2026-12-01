package AdityaVerma.DynamicProgramming.T2LCS.GFG.Medium;
// Problem
/*
Minimum Deletions for Palindrome

Given a string s, the task is to find minimum characters to be removed from the string so that the resultant string forms a palindrome. The order of characters should be maintained.

Examples:

Input: s = "aebcbda"
Output: 2
Explanation: Remove characters 'e' and 'd'.
Input: s = "geeksforgeeks"
Output: 8
Explanation: To make "geeksforgeeks" a palindrome, the longest palindromic subsequence is "eefee" (length 5). The minimum deletions are:
13 (length of s) - 5 = 8.
Constraints:

1 ≤ s.size() ≤ 10^3
 */

public class P5MinimumDeletionsPalindrome {
    public static void main(String[] args) {
        String s = "aebcbda";
        System.out.println(minDeletions(s));
    }


    // Optimal Approach (Top-Down Approach)
    // T(C) = O(3n) + O(n * n) == O(n^2)
    // S(C) = O(2n) + O(n * n) == O(n^2)
    public static int minDeletions(String s) {
        StringBuilder str = new StringBuilder(s);
        str.reverse();
        String s2 = str.toString();

        int n = s.length();
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        return n - dp[n][n];
    }
}
