// Problem: Length of Last Word
// Platform: LeetCode
// Difficulty: Easy
// Topic: String
// Link: https://leetcode.com/problems/length-of-last-word/

// Approach:
// Start at the end of the string and skip any trailing spaces.
// Guard bounds with i >= 0 so empty or all-space strings return 0.
// Count non-space characters backward until hitting a space or index 0.
// Return the accumulated last-word length.

//Solution:
package Strings.Easy;
class Solution {
    public int lengthOfLastWord(String s) {
        if(s.length()==0) return 0;
        int i = s.length()-1;
        int count = 0;
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        for(int j=i;j>=0;j--){
            if(s.charAt(j)!=' ') count++;
            else break;
        }
        return count;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
