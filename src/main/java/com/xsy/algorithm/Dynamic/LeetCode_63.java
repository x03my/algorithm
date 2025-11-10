package com.xsy.algorithm.Dynamic;


/*
给定一个 m x n 的整数数组 grid。一个机器人初始位于 左上角（即 grid[0][0]）。机器人尝试移动到 右下角（即 grid[m - 1][n - 1]）。机器人每次只能向下或者向右移动一步。

网格中的障碍物和空位置分别用 1 和 0 来表示。机器人的移动路径中不能包含 任何 有障碍物的方格。

返回机器人能够到达右下角的不同路径数量。

测试用例保证答案小于等于 2 * 109。
 */

import java.util.concurrent.ForkJoinPool;

public class LeetCode_63 {

    public static void main(String[] args) {

        Solution4 solution4 = new Solution4();
        solution4.uniquePathsWithObstacles(new int[][]{{0,0,0},{0,1,0},{0,0,0}});
    }
}


class Solution4 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid[0][0] == 1){
            return 0;
        }
        if (obstacleGrid.length == 1 && obstacleGrid[0].length == 1){
            return 1;
        }
        int x = obstacleGrid.length;
        int y = obstacleGrid[0].length;
        int[][] dp = new int[x][y];
        for (int i = 1; i < x; i++) {
            if ( obstacleGrid[i][0] == 1){
                // 向下路不通
                dp[i][0] = 0;
                break;
            }
            dp[i][0] = 1;
        }
        for (int i = 1; i < y; i++) {
            if ( obstacleGrid[0][i] == 1){
                // 向右路不通
                dp[0][i] = 0;
                break;
            }
            dp[0][i] = 1;
        }
        for (int i = 1; i < x; i++) {
            for (int j = 1; j < y ; j++) {
                if ( obstacleGrid[i][j] == 1){
                    dp[i][j] = 0;
                    continue;
                }
                if ( obstacleGrid[i][j] == 0){
                    dp[i][j] = dp[i-1][j] + dp[i][j-1];
                }
            }
        }
        return  dp[x-1][y-1];

    }
}
