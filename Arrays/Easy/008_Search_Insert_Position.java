// Problem: Search Insert Position
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/search-insert-position/

// Approach:
// Maintain Two pointers from left and right, search target on middle element if found Bravo, if less than mid right pointer
// mid-1, if more than mid left pointer mid+1 and continue searching by middle until found. Concept same like Binary Search.

// Solution:
class Solution {
    public int searchInsert(int[] nums, int target) {
        int left=0;
        int right=nums.length-1;

        while(left<=right){
            int mid=(left+right)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if (nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return left;
    }
}

// Time complexity: O(logn)
// Space complexity: O(1)