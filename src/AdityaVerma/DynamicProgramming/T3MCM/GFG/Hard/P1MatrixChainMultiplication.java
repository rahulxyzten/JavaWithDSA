package AdityaVerma.DynamicProgramming.T3MCM.GFG.Hard;
// Problem
/*
Matrix Chain Multiplication

Given an array arr[] which represents the dimensions of a sequence of matrices where the ith matrix has the dimensions (arr[i-1] x arr[i]) for i>=1, find the most efficient way to multiply these matrices together. The efficient way is the one that involves the least number of multiplications.

Examples:

Input: arr[] = [2, 1, 3, 4]
Output: 20
Explanation: There are 3 matrices of dimensions 2 × 1, 1 × 3, and 3 × 4, Let this 3 input matrices be M1, M2, and M3. There are two ways to multiply: ((M1 x M2) x M3) and (M1 x (M2 x M3)), note that the result of (M1 x M2) is a 2 x 3 matrix and result of (M2 x M3) is a 1 x 4 matrix.
((M1 x M2) x M3)  requires (2 x 1 x 3) + (2 x 3 x 4) = 30
(M1 x (M2 x M3))  requires (1 x 3 x 4) + (2 x 1 x 4) = 20.
The minimum of these two is 20.
Input: arr[] = [1, 2, 3, 4, 3]
Output: 30
Explanation: There are 4 matrices of dimensions 1 × 2, 2 × 3, 3 × 4, 4 × 3. Let this 4 input matrices be M1, M2, M3 and M4. The minimum number of multiplications are obtained by ((M1 x M2) x M3) x M4). The minimum number is (1 x 2 x 3) + (1 x 3 x 4) + (1 x 4 x 3) = 30.
Input: arr[] = [3, 4]
Output: 0
Explanation: As there is only one matrix so, there is no cost of multiplication.
Constraints:

2 ≤ arr.size() ≤ 100
1 ≤ arr[i] ≤ 200
 */

public class P1MatrixChainMultiplication {
    public static void main(String[] args) {
        int[] arr = {2, 1, 3, 4};
        System.out.println(matrixMultiplication(arr));
    }

    // Optimal Approach (Memoized Approach)
    // T(C) = O(n * n) + O(n * n * n) == O(n^3)
    // S(C) = O(n * n) + O(n), {Recursive Stack) == O(n^2)
    public static int matrixMultiplication(int arr[]) {
        int n = arr.length;
        int[][] memo = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j] = -1;
            }
        }

        return solve(arr, 1, n - 1, memo);
    }

    public static int solve(int[] arr, int i, int j, int[][] memo) {
        if (i >= j) return 0;
        if (memo[i][j] != -1) return memo[i][j];

        int ans = Integer.MAX_VALUE;
        for (int k = i; k <= j - 1; k++) {
            int c1 = solve(arr, i, k, memo);
            int c2 = solve(arr, k + 1, j, memo);
            int c3 = arr[i - 1] * arr[k] * arr[j];

            int tempAns = c1 + c2 + c3;
            ans = Math.min(ans, tempAns);
        }

        memo[i][j] = ans;
        return ans;
    }


    // Brute Force Approach (Recursive Approach)
    // T(C) = O(2^n)
    // S(C) = O(n), {Recursive Stack)
//    public static int matrixMultiplication(int arr[]) {
//        return solve(arr, 1, arr.length - 1);
//    }
//
//    public static int solve(int[] arr, int i, int j) {
//        if (i >= j) return 0;
//
//        int ans = Integer.MAX_VALUE;
//        for (int k = i; k <= j - 1; k++) {
//            int c1 = solve(arr, i, k);
//            int c2 = solve(arr, k + 1, j);
//            int c3 = arr[i - 1] * arr[k] * arr[j];
//
//            int tempAns = c1 + c2 + c3;
//            ans = Math.min(ans, tempAns);
//        }
//
//        return ans;
//    }
}
