package AdityaVerma.DynamicProgramming.T3MCM.GFG.Hard;

public class P4EggDroppingPuzzle {
    public static void main(String[] args) {
        int n = 2, k = 36;
        System.out.println(eggDrop(n, k));
    }

    // Optimal Approach (Top-Down Approach)
    // Because the below Optimal Approach not passed all the Test cases
//    public static int eggDrop(int n, int k) {
//
//    }


    public static int eggDrop(int n, int k) {
        int[][] memo = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= k; j++) {
                memo[i][j] = -1;
            }
        }

        return solve(n, k, memo);
    }

    // Optimal Approach (Optimized Memoized Approach + Binary Search)
    // T(C) = O(n * k) + O(n * k * log K) == O(n * k * log K)
    // Total number of node * work done by a node = O(n * k) * O(log K)
    // S(C) = O(n * k) + O(k), {Recursive Stack) == O(n * k)
    public static int solve(int n, int k, int[][] memo) {
        if (k == 0 || k == 1) return k;
        if (n == 1) return k;
        if (memo[n][k] != -1) return memo[n][k];

        int result = Integer.MAX_VALUE;
        int start = 1, end = k;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            int eggBreak;
            if (memo[n - 1][mid - 1] != -1) eggBreak = memo[n - 1][mid - 1];
            else {
                eggBreak = solve(n - 1, mid - 1, memo);
                memo[n - 1][mid - 1] = eggBreak;
            }

            int eggNotBreak;
            if (memo[n][k - mid] != -1) eggNotBreak = memo[n][k - mid];
            else {
                eggNotBreak = solve(n, k - mid, memo);
                memo[n][k - mid] = eggNotBreak;

            }

            int tempAns = 1 + Math.max(eggBreak, eggNotBreak);
            result = Math.min(result, tempAns);

            if (eggBreak < eggNotBreak) start = mid + 1; // search in higher
            else end = mid - 1; // search in lower
        }

        return memo[n][k] = result;
    }

    // Optimal Approach (Optimized Memoized Approach)
    // T(C) = O(n * k) + O(n * k * k) == O(n * k^2)
    // Total number of node * work done by a node = O(n * k) * O(k)
    // S(C) = O(n * k) + O(k), {Recursive Stack) == O(n * k)
//    public static int solve(int n, int k, int[][] memo) {
//        if (k == 0 || k == 1) return k;
//        if (n == 1) return k;
//        if (memo[n][k] != -1) return memo[n][k];
//
//        int result = Integer.MAX_VALUE;
//        for (int i = 1; i <= k; i++) {
//            int eggBreak;
//            if (memo[n - 1][i - 1] != -1) eggBreak = memo[n - 1][i - 1];
//            else {
//                eggBreak = solve(n - 1, i - 1, memo);
//                memo[n - 1][i - 1] = eggBreak;
//            }
//
//            int eggNotBreak;
//            if (memo[n][k - i] != -1) eggNotBreak = memo[n][k - i];
//            else {
//                eggNotBreak = solve(n, k - i, memo);
//                memo[n][k - i] = eggNotBreak;
//
//            }
//
//            int tempAns = 1 + Math.max(eggBreak, eggNotBreak);
//            result = Math.min(result, tempAns);
//        }
//
//        return memo[n][k] = result;
//    }


    // Brute Force Approach (Recursive Approach)
    // T(C) = O(2^k * k)
    // S(C) = O(k), {Recursive Stack)
//    public static int eggDrop(int n, int k) {
//        if (k == 0 || k == 1) return k;
//        if (n == 1) return k;
//
//        int result = Integer.MAX_VALUE;
//        for (int i = 1; i <= k; i++) {
//            int tempAns = 1 + Math.max(eggDrop(n - 1, i - 1), eggDrop(n, k - i));
//            result = Math.min(result, tempAns);
//        }
//
//        return result;
//    }
}
