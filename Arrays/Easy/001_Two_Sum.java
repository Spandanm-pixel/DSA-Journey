// Problem: Two Sum
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/two-sum/

// Approach:
// Two for loops for doing sum and finding target

// Solution:

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int t=target;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==t){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}

// Time complexity O(n2)
// Space complexity O(1)