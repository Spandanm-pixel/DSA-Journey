// Problem: Intersection of two Arrays II
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link:https://leetcode.com/problems/intersection-of-two-arrays-ii/

// Approach:
// Count how often each element appears in the smaller array using a HashMap<Integer, Integer>,
// then scan the larger array to collect matching elements while decrementing their remaining
// counts in the map so duplicates match their actual frequency.

// Solution:
import java.util.*;
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length){
          return intersect(nums2,nums1);
        }

        Map<Integer,Integer> counts = new HashMap<>();

        for(int num:nums1){
          counts.put(num,counts.getOrDefault(num,0)+1);
        }

        List<Integer> result = new ArrayList<>();
        for(int num:nums2){
          int freq = counts.getOrDefault(num,0);
          if(freq>0){
            result.add(num);
            counts.put(num, freq-1);
          }
        }

        int[] ans = new int[result.size()];
        for(int i=0;i<result.size();i++){
          ans[i] = result.get(i);
        }
        return ans;
    }
}

// Time Complexity : O(m + n)
// Space Complexity: O(min(m, n)) auxiliary space (excluding the output array)