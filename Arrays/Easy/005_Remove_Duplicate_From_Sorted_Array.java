// Problem: Remove duplicate from Sorted Array
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/

// Approach:
// Since nums is sorted in non-decreasing order, duplicates always appear adjacent to each other.
// i scans ahead for a new value that differs from nums[j]. When found, j increments and writes the new unique element into nums[j].
// Return value (j + 1): Because j is zero-indexed, the count of unique elements in

// Solution:
class Solution {
    public int removeDuplicates(int[] nums) {
        int j=0;
        for(int i=1;i<nums.length;i++){
          if(nums[i]!=nums[j]){
            j++;
            nums[j]=nums[i];
          }
        }

        return j+1;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)