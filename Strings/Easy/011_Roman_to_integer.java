// Problem: Roman to Integer
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, HashMap
// Link: https://leetcode.com/problems/roman-to-integer/

// Approach:
// Subtractive rule: Usually Roman numerals add from left to right,
// except when a smaller symbol precedes a larger one (e.g., IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900). 
// Single-pass scan: For each character at index i, compare its value with s.charAt(i + 1). If it is smaller, subtract it from total;
//  otherwise, add it.

//Solution:
package Strings.Easy;
import java.util.HashMap;
import java.util.Map;
class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> values = new HashMap<>();
        values.put('I', 1);
        values.put('V', 5);
        values.put('X', 10);
        values.put('L', 50);
        values.put('C', 100);
        values.put('D', 500);
        values.put('M', 1000);

        int total = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int curr = values.get(s.charAt(i));
            if (i + 1 < n && curr < values.get(s.charAt(i + 1))) {
                total -= curr;
            } else {
                total += curr;
            }
        }

        return total;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)