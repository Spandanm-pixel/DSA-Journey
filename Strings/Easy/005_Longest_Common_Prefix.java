// Problem: Longest Common Prefix
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, Array
// Link: https://leetcode.com/problems/longest-common-prefix/

// Approach:
// Compare character index j from strs[0] against every other string in strs one column at a time before advancing j.
// If any string is too short (j >= strs[i].length()) or mismatches (strs[i].charAt(j) != ch), return strs[0].substring(0, j) immediately. 
// If all columns pass, return strs[0]—avoiding while (true) and inner-loop appends.

// Solution:
package Strings.Easy;
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        for (int j = 0; j < strs[0].length(); j++) {
            char temp = strs[0].charAt(j);

            for (int i = 1; i < strs.length; i++) {
                if (j >= strs[i].length() || strs[i].charAt(j) != temp) {
                    return sb.toString();
                }
            }
            sb.append(temp);
        }

        return sb.toString();
    }
}
// Time Complexity : O(S), where S is the total number of characters across all strings
// Space Complexity: O(1) extra space if you return strs[0].substring(0, j) instead of building sb (or O(m) for sb, where m is the prefix length).