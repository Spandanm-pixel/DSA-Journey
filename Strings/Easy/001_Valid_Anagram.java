// Problem: Valid Anagram
// Platform: LeetCode
// Difficulty: Easy
// Topic: String
// Link: https://leetcode.com/problems/valid-anagram/

// Approach:
// Maintain an Hashmap<character,integer> +1 count if in string 1, and -1 count in string 2
// If final value in hashmap is 0 then its an anagram otherwise not

// Solution:
package Strings.Easy;
import java.util.*;
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;
        
        Map <Character, Integer> count = new HashMap<>();

        for(int i=0;i<s.length();i++){
            Character c1=s.charAt(i);
            Character c2=t.charAt(i);

            count.put(c1,count.getOrDefault(c1,0)+1);
            count.put(c2,count.getOrDefault(c2,0)-1);
        }

        for(int i: count.values()){
            if(i!=0) return false;
        }
        return true;
    }
}
// Time Complexity : O(n)
// Space Complexity: O(k) — at most k entries stored in the HashMap