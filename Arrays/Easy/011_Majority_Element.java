// Problem: Majority Element
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link:https://leetcode.com/problems/majority-element/

// Approach:
// Nested Loop (Brute Force MY APPROACH) How it works: 
// For each element in the array, scan the rest of the array to count how many times it appears,
// then check if that count is greater than n 
// 2.Trade-off: Uses constant extra space (O(1)),
// but takes quadratic time (O(n^2)) because every element can trigger another full scan.

// Boyer–Moore Voting Algorithm (Optimal) How it works:
//  Maintain a single candidate and a count.
//  Increment count when seeing the current candidate, decrement when seeing another value,
//  and pick a new candidate whenever count reaches 0—canceling out equal numbers of majority and non-majority elements
//  until the majority element remains.
//  Trade-off: Runs in a single linear pass (O(n) time) with constant extra space (O(1)).
// Brute Force Solution
// class Solution {
//     public int majorityElement(int[] nums) {
//         int n = nums.length;
//         int count = 0;
//         int num = 0;
//         int precount = 0;
//         int f = Math.floorDiv(n, 2);
//         for (int i = 0; i < n; i++) {
//             if (num != nums[i]) {
//                 for (int j = i; j < n; j++) {
//                     if (nums[i] == nums[j]) {
//                         count++;
//                     }
//                 }
//                 if (count > f && count > precount) {
//                     num = nums[i];
//                     precount = count;
//                 }
//                 count = 0;
//             }
//         }
//         return num;
//     }
// }

// Solution:
class Solution {
    public int majorityElement(int[] nums) {
        int m = 0;
        int count = 0;

        for(int num : nums){
            if(count==0){
                m=num;
            }
            count += (m==num) ? 1 : -1;
        }
        return m;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)
