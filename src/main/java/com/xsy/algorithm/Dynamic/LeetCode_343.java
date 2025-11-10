package com.xsy.algorithm.Dynamic;



/*
给定一个正整数 n ，将其拆分为 k 个 正整数 的和（ k >= 2 ），并使这些整数的乘积最大化。

返回 你可以获得的最大乘积 。
 */
public class LeetCode_343 {
    public static void main(String[] args) {

    }
}

class Solution5 {
    public int integerBreak(int n) {
        if ( n <= 1) return 0;
        if (n == 2) return 1;
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 0;
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            for (int j = 1; j <= i / 2 ; j++) {
                // 下标i为总数和

                // 找最大的dp[i]

                // j * dp[i - j] 表示 （i-j）所在的下标可以拆分
                // j * (i - j)  不拆分(i-j)
                dp[i] = Math.max(dp[i], Math.max(j * dp[i - j], j * (i - j)));
            }
        }
        return dp[n];
    }
}
