// Problem: Add Strings
// Platform: LeetCode
// Difficulty: Easy
// Topic: String
// Link: https://leetcode.com/problems/add-strings/

// Approach:
// Right-to-left addition: Start pointers i and j at the last digits of num1 and num2, mirroring grade-school addition.
// Char-to-int without BigInteger: Subtract '0' (charAt(k) - '0') to convert each digit while respecting the problem constraint of not parsing the full string directly into an integer.
// Carry-aware loop: Continue while either string still has digits or carry != 0 (so a final overflow like 999 + 1 isn't dropped).
// Reverse at the end: Digits are appended in reverse order into StringBuilder, then reversed once before returning.

//Solution:
package Strings.Easy;
class Solution {
    public String addStrings(String num1, String num2) {
        StringBuilder result  = new StringBuilder();
        int i = num1.length()-1;
        int j = num2.length()-1;
        int carry = 0;

        while(i>=0 || j>=0 || carry!=0){
            int digit1 = (i>=0) ? num1.charAt(i)-'0' : 0;
            int digit2 = (j>=0) ? num2.charAt(j)-'0' : 0;
            int sum = digit1+digit2+carry;
            result.append(sum%10);
            carry = sum/10;

            i--;
            j--;
        }

        return result.reverse().toString();
    }
}

// Time complexity: O(\max(m, n)), where m and n are the lengths of num1 and num2.
// Space Complexity: O(\max(m, n)) for the output StringBuilder.