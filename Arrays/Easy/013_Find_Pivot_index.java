// Problem: Find Pivot Index
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/find-pivot-index/

// Approach:
// Nested Loops (My Approach)

//  How it works: For each index `i`, scan backward to sum left elements and forward to sum right elements, then check if both sums are equal.
//  Trade-off: Uses O(1) extra space, but takes O(n^2) time because left and right sums are recomputed from scratch at every index.


//  Total Sum + Running Left Sum (Optimal)

//  How it works: Compute `totalSum` once, maintain a running `leftSum`, and derive the right sum at index `i` as `totalSum - leftSum - nums[i]`—returning `i` as soon as `leftSum` equals that right sum.
//  Trade-off: Runs in O(n) time with O(1) extra space.

// class Solution {
//     public int pivotIndex(int[] nums) {
//         int n = nums.length;
//         int left = 0;
//         int right = 0;
//         for(int i=0;i<n;i++){
          
//           for(int j=i+1;j<n;j++){
//             right = right+nums[j];
//           }

//           for(int k=i-1;k>=0;k--){
//             left = left+nums[k];
//           }
//           if(left==right){
//             return i;
//           }
//           else{
//             left=0;
//             right=0;
//           }

//         }
//         return -1;
//     }
// }


// Solution:
class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int left = 0;
        int sum = 0;
        int right = 0;
        for(int num:nums){
          sum+=num;
        }

        for(int i=0;i<n;i++){
          right = sum - left - nums[i];
          if(left==right){
            return i;
          }
          else{
            left+=nums[i];
          }
        }
        return -1;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)