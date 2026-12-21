// Problem: Ransome Note
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, HashMap
// Link: https://leetcode.com/problems/ransom-note/

// Approach:
// 1. Early-exit if ransomNote is longer than magazine (impossible to form).
// 2. Allocate a 26-slot frequency array for lowercase English letters ('a'-'z') and count occurrences in magazine.
// 3. Scan ransomNote, decrementing each character's count and returning false immediately if it drops below 0.
// 4. Return true once all characters in ransomNote are satisfied.

//Solution:
package Strings.Easy;
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

        int[] counts = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            counts[magazine.charAt(i) - 'a']++;
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            int idx = ransomNote.charAt(i) - 'a';
            if (--counts[idx] < 0) {
                return false;
            }
        }

        return true;
    }
}


// Time Complexity : O(m + n), where m = magazine.length() and n = ransomNote.length().
// Space Complexity: O(1) — fixed int[26] array (no boxing or HashMap overhead).