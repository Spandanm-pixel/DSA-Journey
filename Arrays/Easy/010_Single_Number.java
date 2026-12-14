// Problem: Single Number
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/single-number/

// Approach:
// First Approach was to Sort the array and check adjacent element if not equal then return
// But this approach's Time Complexity is O(nlogn) 
// Optimal Approach is XOR gate.
// My Approach
// class Solution {
//     public int singleNumber(int[] nums) {
//         Arrays.sort(nums);
//         int i=0;
//         while(i<nums.length){
//             if(i==nums.length-1){
//                 return nums[i];
//             }
//             else if(nums[i]==nums[i+1]){
//                 i=i+1+1;
//             }
//             else if(nums[i]!=nums[i+1]){
//                 return nums[i];
//             }
            
//         }
//         return nums[0];
//     }
// }

// Solution:
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)