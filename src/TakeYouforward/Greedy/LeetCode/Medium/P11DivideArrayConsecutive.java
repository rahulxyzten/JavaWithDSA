package TakeYouforward.Greedy.LeetCode.Medium;
// Problem
/*
1296. Divide Array in Sets of K Consecutive Numbers

Given an array of integers nums and a positive integer k, check whether it is possible to divide this array into sets of k consecutive numbers.

Return true if it is possible. Otherwise, return false.



Example 1:

Input: nums = [1,2,3,3,4,4,5,6], k = 4
Output: true
Explanation: Array can be divided into [1,2,3,4] and [3,4,5,6].
Example 2:

Input: nums = [3,2,1,2,3,4,3,4,5,9,10,11], k = 3
Output: true
Explanation: Array can be divided into [1,2,3] , [2,3,4] , [3,4,5] and [9,10,11].
Example 3:

Input: nums = [1,2,3,4], k = 3
Output: false
Explanation: Each array should be divided in subarrays of size 3.


Constraints:

1 <= k <= nums.length <= 105
1 <= nums[i] <= 109


Note: This question is the same as 846: https://leetcode.com/problems/hand-of-straights/
 */

import java.util.*;

public class P11DivideArrayConsecutive {
    public static void main(String[] args) {

    }


    // Optimal Approach (Using TreeMap)
    // T(C) = O(nlogn) + O(nlogn) == O(nlogn)
    // S(C) = O(n)
    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) return false;

        TreeMap<Integer, Integer> tMap = new TreeMap<>();
        for (int num : nums) {
            tMap.put(num, tMap.getOrDefault(num, 0) + 1);
        }

        while (!tMap.isEmpty()) {
            int start = tMap.firstKey();
            for (int i = 0; i < k; i++) {
                int card = start + i;
                if (!tMap.containsKey(card)) return false;
                int frequency = tMap.get(card);
                if (frequency == 1) tMap.remove(card);
                else tMap.put(card, frequency - 1);
            }
        }

        return true;
    }


    // Using Sorting
    // T(C) = O(n) + O(nlogn) + O(n)
    // S(C) = O(n)
//    public boolean isPossibleDivide(int[] nums, int k) {
//        if (nums.length % k != 0) return false;
//
//        Map<Integer, Integer> mpp = new HashMap<>();
//        for (int num : nums) {
//            mpp.put(num, mpp.getOrDefault(num, 0) + 1);
//        }
//
//        Arrays.sort(nums);
//        for (int num : nums) {
//            if (mpp.get(num) > 0) {
//                for (int i = num; i < num + k; i++) {
//                    if (mpp.getOrDefault(i, 0) == 0) return false;
//                    mpp.put(i, mpp.get(i) - 1);
//                }
//            }
//        }
//
//        return true;
//    }
}
