// Problem: Running Sum Of 1D Array
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/running-sum-of-1d-array/

// Approach:
// Maintain one integer sum that calculate sum of all element of nums array in loop 
// within that insert those value of sum in new array.

// Solution:
class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int[] arr2=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            arr2[i]=sum+nums[i];
            sum=arr2[i];
        }
        return arr2;
    }
}
// Time complexity: O(n)
// Space complexity: O(1)