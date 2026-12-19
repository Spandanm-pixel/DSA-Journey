// Problem: Reverse Vowels of a String
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, Two-pointers
// Link: https://leetcode.com/problems/reverse-vowels-of-a-string/

// Approach:
// Maintain two pointer left and right; if vowel not found on left then left++ and similarly if vowel not found on right then right--;
// When found vowels on both side then swap logic; check vowels by extra function.

// Solution:
package Strings.Easy;
class Solution {
    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] charr = s.toCharArray();

        while (left < right) {
            while (left < right && !isVowel(charr[left])) {
                left++;
            }
            while (left < right && !isVowel(charr[right])) {
                right--;
            }

            char temp = charr[left];
            charr[left] = charr[right];
            charr[right] = temp;

            left++;
            right--;
        }

        return new String(charr);
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) != -1;
    }
}

// Time Complexity : O(n)
// Space Complexity: O(1)