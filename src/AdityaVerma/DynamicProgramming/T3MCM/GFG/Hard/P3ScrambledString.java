package AdityaVerma.DynamicProgramming.T3MCM.GFG.Hard;
// Problem
/*
Scrambled String

Given two strings s1 and s2 of equal length, find if s2 is a scrambled version of s1. A scrambled string is formed by recursively splitting the string into two non-empty substrings and rearranging them randomly (s = x + y or s = y + x) and then recursively scramble the two substrings.

Note: A scrambled string is different from an anagram.

Examples:

Input: s1 = "coder", s2 = "ocder"
Output: true
Explanation: Split the string "coder" into two substrings, "co" and "der". Then, split "co" into "c" and "o" and swap them to obtain "oc". Combining the scrambled substring "oc" with "der" gives "ocder". Therefore, "ocder" is a scrambled form of "coder".
Input: s1 = "abcde", s2 = "caebd"
Output: false
Explanation: "caebd" is not a scrambled form of "abcde".
Constrains:
1 ≤ s1.size() = s2.size() ≤ 50
s1 and s2 only contains lowercase English letter.
 */

import java.util.HashMap;

public class P3ScrambledString {
    public static void main(String[] args) {
        String s1 = "coder", s2 = "ocder";
        System.out.println(isScramble(s1, s2));
    }


    // Optimal Approach (Memoized Approach)
    // T(C) = O(n^2) * O(n * n) == O(n^4)
    // Total number of node * work done by a node = O(n^2) * O(n * n)
    // S(C) = O(n * n * n) + O(n), {Recursive Stack) == O(n^3)
    public static boolean isScramble(String s1, String s2) {
        if (s1.isEmpty() && s2.isEmpty()) return true;
        if (s1.length() != s2.length()) return false;
        // if (s1.isEmpty() || s2.isEmpty()) return false;
        // This case is redundant because it is handled by the 2nd case
        //s1 = "" then s2 = "abc" if (0 != 3) return false;
        HashMap<String, Boolean> mpp = new HashMap<>();

        return solve(s1, s2, mpp);
    }

    public static boolean solve(String s1, String s2, HashMap<String, Boolean> mpp) {
        if (s1.equals(s2)) return true;
        if (s1.length() <= 1) return false;
        StringBuilder temp = new StringBuilder();
        temp.append(s1);
        temp.append(" ");
        temp.append(s2);
        if (mpp.containsKey(temp.toString())) return mpp.get(temp.toString());

        int n = s1.length();
        boolean flag = false;
        for (int i = 1; i <= n - 1; i++) {
            boolean case1 = solve(s1.substring(0, i), s2.substring(n - i), mpp) && solve(s1.substring(i), s2.substring(0, n - i), mpp);
            boolean case2 = solve(s1.substring(0, i), s2.substring(0, i), mpp) && solve(s1.substring(i), s2.substring(i), mpp);

            if (case1 || case2) {
                flag = true;
                break;
            }
        }

        mpp.put(temp.toString(), flag);
        return flag;
    }


    // Brute Force Approach (Recursive Approach)
    // T(C) = O(4^n * n)
    // S(C) = O(n), {Recursive Stack) * O(n), {Sub String} = O(n^2)
//    public static boolean isScramble(String s1, String s2) {
//        if (s1.isEmpty() && s2.isEmpty()) return true;
//        if (s1.length() != s2.length()) return false;
//        // if (s1.isEmpty() || s2.isEmpty()) return false;
//        // This case is redundant because it is handled by the 2nd case
//        //s1 = "" then s2 = "abc" if (0 != 3) return false;
//
//        return solve(s1, s2);
//    }
//
//    public static boolean solve(String s1, String s2) {
//        if (s1.equals(s2)) return true;
//        if (s1.length() <= 1) return false;
//
//        int n = s1.length();
//        boolean flag = false;
//        for (int i = 1; i <= n - 1; i++) {
//            boolean case1 = solve(s1.substring(0, i), s2.substring(n - i)) && solve(s1.substring(i), s2.substring(0, n - i));
//            boolean case2 = solve(s1.substring(0, i), s2.substring(0, i)) && solve(s1.substring(i), s2.substring(i));
//
//            if (case1 || case2) {
//                flag = true;
//                break;
//            }
//        }
//
//        return flag;
//    }
}
