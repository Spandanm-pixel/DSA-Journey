// Problem: Plus One
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/remove-element/

// Approach:
// 

// Solution:
class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        for(int i=n-1;i>=0;i--){
            if(digits[i]<9){
                digits[i]++;
                return digits;
            }
            digits[i]=0;
        }

        int[] arr=new int[n+1];
        arr[0]=1;
        return arr;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)