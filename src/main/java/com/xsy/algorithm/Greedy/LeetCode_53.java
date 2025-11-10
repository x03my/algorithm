package com.xsy.algorithm.Greedy;

public class LeetCode_53 {
    public static void main(String[] args) {
        Solution2 solution2 = new Solution2();
        int i = solution2.maxSubArray(new int[]{5,4,-1,7,8});
        System.out.println(i);
    }
}


/*
给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。

子数组是数组中的一个连续部分。

 */

class Solution2 {
    public int maxSubArray(int[] nums) {
        int count = 0 , result = nums[0];  // result记录最大和   count当前和
        for (int i = 0; i < nums.length; i++) {
            count += nums[i];

            if (count > result){
                // 每次加完 与result比较
                result = count;
            }
            // 当和为负数跳过当前元素 不是数为负数就跳过
            if( count < 0){
                count = 0;
            }
        }
        return result;
    }
}
