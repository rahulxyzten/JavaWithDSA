package AdityaVerma.DynamicProgramming.T2LCS.GFG.Medium;
// Problem (Code studio)
/*
Print Longest Common Subsequence

Problem statement
You are given two strings ‘s1’ and ‘s2’.

Return the longest common subsequence of these strings.
If there’s no such string, return an empty string. If there are multiple possible answers, return any such string.

Note:
Longest common subsequence of string ‘s1’ and ‘s2’ is the longest subsequence of ‘s1’ that is also a subsequence of ‘s2’. A ‘subsequence’ of ‘s1’ is a string that can be formed by deleting one or more (possibly zero) characters from ‘s1’.

Example:
Input: ‘s1’  = “abcab”, ‘s2’ = “cbab”
Output: “bab”
Explanation:
“bab” is one valid longest subsequence present in both strings ‘s1’ , ‘s2’.
Detailed explanation ( Input/output format, Notes, Images )

Sample Input 1:
5 6
ababa
cbbcad
Expected Answer:
"bba"
Output on console:
1
Explanation of sample output 1:
“bba” is only possible longest subsequence present in both s1 = “ababa” and s2 = “cbbcad”. '1' is printed if the returned string is equal to "bba".


Sample Input 2:
3 3
xyz
abc
Expected Answer:
""
Output on console:
1
Explanation of sample output 2:
There’s no subsequence of ‘s1’ that is also present in ‘s2’. Thus an empty string is returned and '1' is printed.

Expected Time Complexity:
Try to solve this in O(n*m). Where ‘n’ is the length of ‘s1’ and ‘m’ is the length of ‘s2’.
Constraints:
1 <= n, m <= 10^3
Time Limit: 1 sec
 */

public class P2PrintLCS {
    public static void main(String[] args) {
        String s1 = "abcab", s2 = "cbab";
        System.out.println(findLCS(s1.length(), s2.length(), s1, s2));
    }


    // Optimal Approach (Top-Down Approach)
    // T(C) = O(n * m) + O(n + m) + O(min(n,m)) == O(n * m)
    // S(C) = O(n * m) + O(min(n,m)) == O(n * m)
    public static String findLCS(int n, int m, String s1, String s2) {
        int[][] dp = new int[n + 1][m + 1];
        // Initialization is not required because int matrix default value is 0

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        int i = n, j = m;
        StringBuilder result = new StringBuilder();
        while (i >= 1 && j >= 1) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                result.append(s1.charAt(i - 1));
                i--;
                j--;
            } else {
                if (dp[i][j - 1] > dp[i - 1][j]) j--;
                else i--;
            }
        }

        return result.reverse().toString();
    }
}
