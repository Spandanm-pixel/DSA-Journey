// Problem: Maximum Product Subarray
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array
// Link: https://leetcode.com/problems/maximum-product-subarray/

// Approach:
// Track both maxProd and minProd ending at i.
//  On a negative number, swap them first so the most negative product can flip into the new max; update result with maxProd.
//Solution:
class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            if (curr < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(curr, maxProd * curr);
            minProd = Math.min(curr, minProd * curr);
            result = Math.max(result, maxProd);
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: (1)