package AdityaVerma.DynamicProgramming.T2LCS.GFG.Medium;
// Problem
/*
Longest Common Substring

Given two strings s1 and s2, determine the length of the longest substring that appears in both strings.

Examples:

Input: s1 = "ABCDGH", s2 = "ACDGHR"
Output: 4
Explanation: The longest common substring is "CDGH" with a length of 4.
Input: s1 = "abc", s2 = "acb"
Output: 1
Explanation: The longest common substrings are "a", "b", "c" all having length 1.
Input: s1 = "YZ", s2 = "yz"
Output: 0
Explanation: Comparison is case-sensitive, so 'Y' ≠ 'y' and 'Z' ≠ 'z'. Hence, no common substring exists.
Constraints:

1 ≤ s1.size(), s2.size() ≤ 10^3
s1 consists only of English alphabets
s2 consists only of English alphabets
 */

public class P1LongestCommonSubstring {
    public static void main(String[] args) {
        String s1 = "ABCDGH", s2 = "ACDGHR";
        System.out.println(longCommSubstr(s1, s2));
    }

    // Optimal Approach (Top-Down Approach)
    // T(C) = O(n * m)
    // S(C) = O(n * m)
    public static int longCommSubstr(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        int[][] dp = new int[n + 1][m + 1];
        // Initialization is not required because int matrix default value is 0

        int maxLength = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                    maxLength = Math.max(maxLength, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }

        // You can do this also
//        int maxLength = 0;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= m; j++) {
//                maxLength = Math.max(maxLength, dp[i][j]);
//            }
//        }

        return maxLength;
    }
}