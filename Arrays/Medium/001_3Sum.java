// Problem: 3Sum
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array, Two-pointer
// Link: https://leetcode.com/problems/3sum/

// Approach:
// Sort first (Arrays.sort(nums))
// Puts elements in non-decreasing order so:
// You can adjust a 3-element sum monotonically using two pointers.
// Equal values are adjacent, making duplicate skipping possible.
// Outer loop fixes the first element (i from 0 to n - 3)
// Treats nums[i] as the smallest value of a candidate triplet.
// if (i > 0 && nums[i] == nums[i - 1]) continue; skips any duplicate first element so you don't re-run the inner search for the same anchor.
// Inner two-pointer scan (j = i + 1, k = n - 1)
// Computes sum = nums[i] + nums[j] + nums[k].
// sum == 0: Adds Arrays.asList(nums[i], nums[j], nums[k]), moves both pointers inward (j++, k--), then runs while (j < k && nums[j] == nums[j - 1]) j++; to skip repeated values on the left side of the pair.
// sum < 0: Sum is too small → j++ to increase it.
// sum > 0: Sum is too large → k-- to decrease it.

//Solution:
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);

        for(int i=0;i<n-2;i++){
            int j=i+1,k=n-1;
            if(i>0 && nums[i]==nums[i-1]) continue;

            while(j<k){
                int sum = nums[i]+nums[j]+nums[k];
                if(sum == 0){
                    ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1]) j++;
                }else if(sum<0) j++;
                else k--;
            }
        }
            
        return ans;
    }
}

// Time Complexity: O(nlogn + n^2) = O(n^2)
// Space Complexity: O(1)