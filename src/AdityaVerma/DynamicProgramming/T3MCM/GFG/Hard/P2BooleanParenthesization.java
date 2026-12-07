package AdityaVerma.DynamicProgramming.T3MCM.GFG.Hard;
// problem
/*
Boolean Parenthesization

Given a string s representing a valid boolean expression, count the number of ways to parenthesize it so that it evaluates to true. The symbols are 'T' for true and 'F' for false, and the operators are '&' for AND, '|' for OR and '^' for XOR. Since the answer can be large, return it modulo 109+7.

Examples:

Input: s = "T|T&F^T"
Output: 4
Explanation: The expression evaluates to true in 4 ways: ((T|T)&(F^T)), (T|(T&(F^T))), (((T|T)&F)^T) and (T|((T&F)^T)).
Input: s = "F&T"
Output: 0
Explanation: The only parenthesization is F&T, which evaluates to false.
Constraints:

1 ≤ s.size() ≤ 100
s consists only of the characters T F & | and ^
s has an odd length.
s[i] must be T or F at even indices
s[i] must be & | or ^ at odd indices
 */

import java.util.HashMap;

public class P2BooleanParenthesization {
    public static void main(String[] args) {
        String s = "T|T&F^T";
        System.out.println(countWays(s));
    }

    // Optimal Approach (Top-Down Approach)
    // Because the below Optimal Approach not passed all the Test cases



    // Optimal Approach (Memoized Approach)
    // T(C) = O(n^2 * n) == O(n^3)
    // Total number of node * work done by a node = O(n^2) * O(n)
    // S(C) = O(n * n) + O(n), {Recursive Stack) == O(n^2)
    public static int countWays(String s) {
        HashMap<String, Integer> mpp = new HashMap<>();
        return solve(s, 0, s.length() - 1, true, mpp);
    }

    public static int solve(String s, int i, int j, boolean isTure, HashMap<String, Integer> mpp) {
        if (i > j) return 0;
        if (i == j) {
            if (isTure) return (s.charAt(i) == 'T') ? 1 : 0;
            else return (s.charAt(i) == 'F') ? 1 : 0;
        }
        StringBuilder temp = new StringBuilder();
        temp.append(i);
        temp.append(" ");
        temp.append(j);
        temp.append(" ");
        temp.append(isTure);
        if (mpp.containsKey(temp.toString())) return mpp.get(temp.toString());

        int ans = 0;
        for (int k = i + 1; k <= j - 1; k++) {
            int leftT = solve(s, i, k - 1, true, mpp);
            int leftF = solve(s, i, k - 1, false, mpp);
            int rightT = solve(s, k + 1, j, true, mpp);
            int rightF = solve(s, k + 1, j, false, mpp);

            if (s.charAt(k) == '&') {
                if (isTure) ans = ans + (leftT * rightT);
                else ans = ans + (leftF * rightF) + (leftF * rightT) + (leftT * rightF);
            } else if (s.charAt(k) == '|') {
                if (isTure) ans = ans + (leftT * rightT) + (leftT * rightF) + (leftF * rightT);
                else ans = ans + (leftF * rightF);
            } else { // s.charAt(k) == '^'
                if (isTure) ans = ans + (leftF * rightT) + (leftT * rightF);
                else ans = ans + (leftF * rightF) + (leftT * rightT);
            }
        }

        mpp.put(temp.toString(), ans);
        return ans;
    }


    // Brute Force Approach (Recursive Approach)
    // T(C) = O(4^n * n)
    // S(C) = O(n), {Recursive Stack)
//    public static int countWays(String s) {
//        return solve(s, 0, s.length() - 1, true);
//    }
//
//    public static int solve(String s, int i, int j, boolean isTure) {
//        if (i > j) return 0;
//        if (i == j) {
//            if (isTure) return (s.charAt(i) == 'T') ? 1 : 0;
//            else return (s.charAt(i) == 'F') ? 1 : 0;
//        }
//
//        int ans = 0;
//        for (int k = i + 1; k <= j - 1; k++) {
//            int leftT = solve(s, i, k - 1, true);
//            int leftF = solve(s, i, k - 1, false);
//            int rightT = solve(s, k + 1, j, true);
//            int rightF = solve(s, k + 1, j, false);
//
//            if (s.charAt(k) == '&') {
//                if (isTure) ans = ans + (leftT * rightT);
//                else ans = ans + (leftF * rightF) + (leftF * rightT) + (leftT * rightF);
//            } else if (s.charAt(k) == '|') {
//                if (isTure) ans = ans + (leftT * rightT) + (leftT * rightF) + (leftF * rightT);
//                else ans = ans + (leftF * rightF);
//            } else { // s.charAt(k) == '^'
//                if (isTure) ans = ans + (leftF * rightT) + (leftT * rightF);
//                else ans = ans + (leftF * rightF) + (leftT * rightT);
//            }
//        }
//
//        return ans;
//    }
}
