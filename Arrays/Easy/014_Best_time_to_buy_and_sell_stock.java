// Problem: Best time to buy and sell stock
// Platform: LeetCode
// Difficulty: Easy
// Topic: Array
// Link:https://leetcode.com/problems/best-time-to-buy-and-sell-stock/submissions/

// Approach:
// Scan the `prices` array once from left to right while tracking the lowest buying price seen so far (`min`). At each step:
// If the current price is lower than `min`, update `min` to this cheaper buy price.
// Otherwise, compute the profit from buying at `min` and selling today (`prices[i] - min`), updating `profit` if it beats the best profit found so far.
// This runs in **$O(n)$** time and **$O(1)$** space because every past buy-sell pair is evaluated against the running minimum in a single pass.

// Solution:
class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int profit=0;
        int min=prices[0];

        for(int i=1;i<n;i++){
            if(prices[i]<min) min=prices[i];
            else{
                int dif = prices[i]-min;
                if(dif>profit) profit=dif;
            }
        }


        return profit;
    }
}

// Time complexity: O(n)
// Space complexity: O(1)