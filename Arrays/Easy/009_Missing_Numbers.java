// Problem: Missing Number
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/missing-number/

// Approach:
// Do sum of the Array and sum of all number in range 0-n then subtract both sums and we get the answer.

// Solution:
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int sumarr = 0;

        for(int i=0;i<=n;i++){
            sum = sum+i;
        }

        for(int i=0;i<n;i++){
            sumarr = sumarr+nums[i];
        }

        int mn = sum-sumarr;
        return mn;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)