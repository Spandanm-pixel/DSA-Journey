// Problem: Find Minimum in Rotated Sorted Array
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array, Binary Search
// Link: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/

// Approach:
// Use binary search comparing nums[mid] with nums[right] to narrow down the range containing the rotation pivot:
// Start with left = 0 and right = nums.length - 1.
// While left < right, compute mid = left + (right - left) / 2.
// If nums[mid] > nums[right], the minimum is strictly to the right, so set left = mid + 1.
// Otherwise, mid could be the minimum, so set right = mid.
// Return nums[left] once left == right.

//Solution:
class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int left = 0, right = n-1;
        int mid = 0;

        while(left<right){
            mid = left + (right-left)/2;
            if(nums[mid]>nums[right]) left = mid+1;
            else right = mid;
        }

        return nums[left];
    }
}

// Time Complexity : O(logn) mentioned in question
// Space Complexity : O(1)