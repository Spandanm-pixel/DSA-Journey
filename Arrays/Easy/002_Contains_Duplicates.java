// Problem: Contains Duplicate
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array/Hashset
// Link: https://leetcode.com/problems/contains-duplicate/

// Approach:
// Using Hashset Because Hashset conatain unique Values only

// Solution:

import java.util.HashSet;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        
        for(int i=0;i<nums.length;i++){
          if(set.contains(nums[i])){
            return true;
          }
          set.add(nums[i]);
        }

        return false;
    }
}

// Time complexity: O(n)
// Space complexity: O(n)