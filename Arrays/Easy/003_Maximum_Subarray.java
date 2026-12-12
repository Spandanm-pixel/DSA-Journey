// Problem: Maximum Subarray
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array
// Link: https://leetcode.com/problems/maximum-subarray/

// Approach:
// Used to integer current to perform and find maximum between new value and sum of new value and current.
// max to keep track of maximum sum value. 

// Solution:
class Solution {
    public int maxSubArray(int[] nums) {
        int current=nums[0];
        int max=nums[0];

        for(int i=1;i<nums.length;i++){
          current = Math.max(nums[i],current+nums[i]);
          max = Math.max(max,current);
        }

        return max;
    }
}
// Time complexity: O(n)
// Space complexity: O(1)