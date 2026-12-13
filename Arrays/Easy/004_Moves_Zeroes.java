// Problem: Move Zeroes
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/move-zeroes/

// Approach:
// First Arranged all non-zeores number first and then added zeroes at back.

// Solution:
class Solution {
    public void moveZeroes(int[] nums) {
      int j=0;
      for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
          nums[j]=nums[i];
          j++;
        }
      }

      for(int i=j;i<nums.length;i++){
        nums[i]=0;
      }
      
    }
}


// Time complexity: O(n)
// Space complexity: O(1)