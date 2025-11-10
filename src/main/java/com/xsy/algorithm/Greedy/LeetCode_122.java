package com.xsy.algorithm.Greedy;

public class LeetCode_122 {
    public static void main(String[] args) {
        int i = new Solution3().maxProfit(new int[]{7, 1, 5, 3, 6, 4});
        System.out.println(i);
    }
}

/*

 */


class Solution3 {
    public int maxProfit(int[] prices) {
        int count = 0;
        for (int i = 1; i < prices.length; i++) {
            if ( prices[i] - prices[i-1] > 0){
                count += prices[i] - prices[i-1];
            }
        }
        return count;
    }
}