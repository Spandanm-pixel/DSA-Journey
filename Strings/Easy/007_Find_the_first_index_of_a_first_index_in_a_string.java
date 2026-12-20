// Problem: find the first index of a first index in a string
// Platform: LeetCode
// Difficulty: Easy
// Topic: String
// Link: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/

/*
 * Approach:
 * 1. Handle the empty-needle edge case and bound the outer loop to n - m so haystack.charAt(i + j) never goes out of bounds.
 * 2. For each candidate start index i, advance j while characters of haystack and needle match.
 * 3. If j reaches m, the full needle matched at index i, so return i.
 * 4. If no starting index produces a full match, return -1.
 */
package Strings.Easy;
class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m == 0) return 0;

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == m) {
                return i;
            }
        }
        return -1;
    }
}

// Time Complex: O(n.m)
// Space Complexity: O(1)