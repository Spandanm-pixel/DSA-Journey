// Problem: Rotate Image
// Platform: LeetCode
// Difficulty: Medium
// Topic: Arrays
// Link: https://leetcode.com/problems/rotate-image/

// Approach:
// Firstly flip element along diagonal i.e Transpose of Image
// Then individually swap corner elment for eg. m[0,0] swap with m[0,3] m of size nxn.
//Solution:
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i=0; i<n; i++){
          for(int j=i+1; j<n; j++){
            int temp = matrix[i][j];
            matrix[i][j] = matrix[j][i];
            matrix[j][i] = temp;
          }
        }

        for(int i=0; i<n; i++){
          int jd = n-1;
          for(int j=0; j<n/2;j++){
            int temp = matrix[i][j];
            matrix[i][j] = matrix[i][jd];
            matrix[i][jd] = temp;
            jd--;
          }
        }
        
    }
}

// Time Complexity: O(n^2)
// Space Complexity: O(1)