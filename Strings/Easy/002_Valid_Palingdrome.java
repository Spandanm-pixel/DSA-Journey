// Problem: Valid Palingdrome
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, Two-pointers
// Link: https://leetcode.com/problems/valid-palindrome/

// Approach:
// Maintain two pointer left and right; left check if alphanumeric character stay or else left++;
// similarly for right check if alphanumeric character stay or else right++;
// Check if both not matches and return false else after the loop it will be true

// Solution:
package Strings.Easy;
class Solution {
    public boolean isPalindrome(String s) {
        if(s.isBlank()) return true;
        String lower = s.toLowerCase();
        int left = 0;
        int right = s.length()-1;

        while(left<right){
            while(left<right && !Character.isLetterOrDigit(lower.charAt(left))){
                left++;
            }

            while(left<right && !Character.isLetterOrDigit(lower.charAt(right))){
                right--;
            }
            if(lower.charAt(left)!=lower.charAt(right)) return false;

            left++;
            right--;
        }

        return true;
    }
}

// Time Complexity : O(n)
// Space Complexity: O(n)