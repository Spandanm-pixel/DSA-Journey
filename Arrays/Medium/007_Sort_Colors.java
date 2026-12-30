// Problem: Sort Colors
// Platform: LeetCode
// Difficulty: Medium
// Topic: Arrays, Two-pointer
// Link: https://leetcode.com/problems/sort-colors/

// Approach:
// A two-pass counting sort: first scan nums to count how many 0s, 1s, and 2s exist (a, b, c),
//  then overwrite nums from index 0 using three while loops.
//Solution:
class Solution {
    public void sortColors(int[] nums) {
        int a=0;
        int b=0;
        int c=0;
        int pos=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                a++;
            }
            if(nums[i]==1){
                b++;
            }
            if(nums[i]==2){
                c++;
            }
        }
        while(a>0){
            nums[pos]=0;
            a--;
            pos++;
        }
        while(b>0){
            nums[pos]=1;
            b--;
            pos++;
        }
        while(c>0){
            nums[pos]=2;
            c--;
            pos++;
        }
    
        
    }
}
// Time Complexity: O(n)
// Space Complexity: O(1)