// Problem: First Unique Character in a String
// Platform: LeetCode
// Difficulty: Easy
// Topic: String
// Link: https://leetcode.com/problems/first-unique-character-in-a-string/

// Approach:
/*
 * Approach: For each index i, reset count to zero and scan every index j in the string.
 * Whenever a different index j has the same character as i, break out early because
 * the character is repeated; otherwise increment count. If the inner loop finishes
 * without breaking, count equals s.length(), meaning no duplicate exists and i is
 * the first unique character index. If no index satisfies this, return -1.
 */

//Solution:
package Strings.Easy;
class Solution {
    public int firstUniqChar(String s) {
        for (int i = 0; i < s.length(); i++) {
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (i != j && s.charAt(i) == s.charAt(j)) {
                    break;
                }
                count++;
            }
            if (count == s.length()) {
                return i;
            }
        }
        return -1;
    }
}

// Time Complex: O(n^2)
// Space Complexity: O(1)