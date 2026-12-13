// Problem: Plus One
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link: https://leetcode.com/problems/remove-element/

// Approach:
// Scan from the last digit to the first: set any `9` to `0` and carry left, or increment the first digit less than `9` and return immediately.
// If all digits were `9`, return a new array of length `n + 1` with `1` at index `0` and `0`s elsewhere.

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