// Problem: Product of Array Except Sum
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array
// Link: https://leetcode.com/problems/product-of-array-except-self/

// Approach:
// Division approach (brief):Count zeros and multiply all non-zero elements into prod.zeros > 1: Return all 0s.zeros == 1:
// Put prod at the zero's index;
// 0 everywhere else.zeros == 0: Set ans[i] = prod / nums[i].

//Solution:
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int n = nums.length;
        int zerocount = 0;
        long mul = 1;

        for(int x : nums) {
            if (x==0){
                zerocount++;
            }else{
                mul *= x;
            }
        }

        if(zerocount > 1){
            return ans;
        }

        for(int i=0;i<n;i++){
            if(zerocount ==1 ){
                ans[i] = (nums[i]==0) ? (int) mul : 0;
            }else{
                ans[i]=(int) mul /nums[i];
             }
            
        }
        return ans;
    }
}

// Time Complexity: O(n)
// Space Complexity; O(1)