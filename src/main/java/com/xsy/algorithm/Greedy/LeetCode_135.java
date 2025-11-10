package com.xsy.algorithm.Greedy;

/*
n 个孩子站成一排。给你一个整数数组 ratings 表示每个孩子的评分。

你需要按照以下要求，给这些孩子分发糖果：

每个孩子至少分配到 1 个糖果。
相邻两个孩子中，评分更高的那个会获得更多的糖果。
请你给每个孩子分发糖果，计算并返回需要准备的 最少糖果数目 。



示例 1：

输入：ratings = [1,0,2]
输出：5
解释：你可以分别给第一个、第二个、第三个孩子分发 2、1、2 颗糖果。
示例 2：

输入：ratings = [1,2,2]
输出：4
解释：你可以分别给第一个、第二个、第三个孩子分发 1、2、1 颗糖果。
     第三个孩子只得到 1 颗糖果，这满足题面中的两个条件。

 */


import com.sun.org.apache.xpath.internal.SourceTree;

public class LeetCode_135 {


    public static void main(String[] args) {

        Solution8 solution8 = new Solution8();
        int candy = solution8.candy(new int[]{1,3,4,5,2});
        System.out.println(candy);

    }
}

class Solution8 {
    public int candy(int[] ratings) {
        return candyMin(ratings);
    }

    private int candyMin(int[] ratings) {
        int count = 0;
        // 先判断右边大于左边，在判断左大于右边
        int[] result = new int[ratings.length];

        result[0] = 1;
        for (int i = 1; i < ratings.length; i++) {
            if ( ratings[i] > ratings[i - 1]) {
                result[i] = result[i-1] + 1;
            }else{
                result[i] = 1;
            }
        }
        count += result[result.length - 1];
        for (int i = ratings.length - 2 ; i >= 0 ; i--) {
            if ( ratings[i] > ratings[i + 1]) {
                result[i] = result[i] > result[i + 1] + 1 ? result[i] : result[i + 1] + 1;
            }
            count += result[i];
        }
        return count;
    }
}