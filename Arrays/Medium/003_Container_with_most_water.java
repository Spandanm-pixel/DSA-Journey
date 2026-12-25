// Problem: Container with most water
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array, Two-pointer
// Link: https://leetcode.com/problems/container-with-most-water/

// Approach:
// Two-pointer greedy. Start at both ends (i, j), compute area = (j - i) * min(height[i], height[j]),
// update areamax, and move the shorter pointer inward (moving the taller one can never beat the current area).

//Solution:
class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int areamax = 0;
        if(n==0) return 0;

        for(int i=0;i<n;i++){
            for(int j=i+1; j<n;j++){
                int area =(j-i) * Math.min(height[i],height[j]);
                if (area>areamax) areamax = area;
            }
        }

        return areamax;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)