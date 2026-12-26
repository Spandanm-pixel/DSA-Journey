// Problem: Subarray sum equals k
// Platform: LeetCode
// Difficulty: Medium
// Topic: Array, Prefix Sum
// Link: https://leetcode.com/problems/container-with-most-water/

// Approach:
// Precompute prefixSum[0..n-1] in $O(n)$ time and $O(n)$ space, where prefixSum[j] is the sum of nums[0..j].
// Check subarrays starting at index 0 explicitly via if (prefixSum[j] == k) count++; (this replaces seeding map.put(0, 1)).
// Check subarrays starting after index 0 via prefixSum[j] - prefixSum[i] == k, looking up val = prefixSum[j] - k in map to count all earlier indices i < j that match.
// Update map with prefixSum[j] after checking val, so the current index isn't paired with itself.
//Solution:
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        int[] prefixSum = new int[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        Map<Integer, Integer> map = new HashMap<>();

        for (int j = 0; j < n; j++) {
            if (prefixSum[j] == k) {
                count++;
            }

            int val = prefixSum[j] - k;
            if (map.containsKey(val)) {
                count += map.get(val);
            }

            map.put(prefixSum[j], map.getOrDefault(prefixSum[j], 0) + 1);
        }

        return count;
    }
}

// Time Complexity: O(n)
// Space Complexity O(n)