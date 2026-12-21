// Problem: Is Subsequence
// Platform: LeetCode
// Difficulty: Easy
// Topic: String, TwoPointer
// Link: https://leetcode.com/problems/is-subsequence/

/*
Approach: 
Maintain two pointer one on t and another on s. if character of s and t matches increase count and increase pointer of s.
if count matches the size of s then return true else false.
*/

//Solution:
package Strings.Easy;
class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.length()>t.length()) return false;
        if(s.length()==0 && t.length()>0) return true;
        int count=0;
        int j=0;
        for(int i=0;i<t.length();i++){
            if(t.charAt(i)==s.charAt(j)){
                count++;
                j++;
                if(s.length()==j) break;
            }
        }
        if(count == s.length()) return true;
        else return false;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)