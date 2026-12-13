// Problem: Remove Element
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/remove-element/

// Approach:
// i scans form beginning for a new value that differs from val. When found, j increments and writes the new unique element into nums[j].
// Return value (j + 1): Because j is zero-indexed, the count of unique elements in

// Solution:
class Solution {
    public int removeElement(int[] nums, int val) {
        int j=-1;
        for(int i=0;i<nums.length;i++){
          if(nums[i]!=val){
            j++;
            nums[j]=nums[i];
          }
        }

        return j+1;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)
