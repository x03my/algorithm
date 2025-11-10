package com.xsy.algorithm.Dynamic;

/*
一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为 “Start” ）。

机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为 “Finish” ）。

问总共有多少条不同的路径？
 */

import jdk.nashorn.internal.objects.annotations.Where;

public class LeetCode_62 {
    public static void main(String[] args) {
        Solution3 solution3 = new Solution3();
        int i = solution3.uniquePaths(3,3);
        System.out.println(i);

    }
}

class Solution3 {
    public int uniquePaths(int m, int n) {
        int i = 0 , j = 0;
         int[][] dp = new int[m][n];
        // 初始化dp属猪
        while (true){
            // 由于只能右 下走
            if( j < n){
                dp[0][j++] = 1;
            }
            if ( i < m){
                dp[i++][0] = 1;
            }
            if ( j == n && m == i){
                break;
            }
        }
        for (i = 1; i < m; i++) {
            for (j = 1; j < n ; j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
    }
/*
    private int countNumber(int x , int y){
        if ( y == 0 || x == 0 ){
            return 1;
        }
        return countNumber(x , y - 1) + countNumber(x - 1, y);
    }
*/

}
