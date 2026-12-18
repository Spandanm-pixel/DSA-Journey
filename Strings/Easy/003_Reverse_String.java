// Problem: Reverse String
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, Two-pointers
// Link: https://leetcode.com/problems/reverse-string/

// Approach:
// Maintain two pointer left and right; and apply swap logic

// Solution:
package Strings.Easy;
class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length-1;
        Character c = 'x'; 

        while(left<right){
            c=s[left];
            s[left]=s[right];
            s[right]=c;
            left++;
            right--;
        }
    }
}

// Time Complexity : O(n)
// Space Complexity: O(1)