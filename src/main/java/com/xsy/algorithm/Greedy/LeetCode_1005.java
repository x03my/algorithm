package com.xsy.algorithm.Greedy;

/*
给你一个整数数组 nums 和一个整数 k ，按以下方法修改该数组：

选择某个下标 i 并将 nums[i] 替换为 -nums[i] 。
重复这个过程恰好 k 次。可以多次选择同一个下标 i 。

以这种方式修改数组后，返回数组 可能的最大和 。



示例 1：

输入：nums = [4,2,3], k = 1
输出：5
解释：选择下标 1 ，nums 变为 [4,-2,3] 。
示例 2：

输入：nums = [3,-1,0,2], k = 3
输出：6
解释：选择下标 (1, 2, 2) ，nums 变为 [3,1,0,2] 。
示例 3：

输入：nums = [2,-3,-1,5,-4], k = 2
输出：13
解释：选择下标 (1, 4) ，nums 变为 [2,3,-1,5,4] 。
 */


import java.util.Arrays;

public class LeetCode_1005 {
    public static void main(String[] args) {
        Solution6 solution6 = new Solution6();
        int i = solution6.largestSumAfterKNegations(new int[]{-2,4,4,4,6,3}, 1);
        System.out.println(i);
    }
}


class Solution6 {
    public int largestSumAfterKNegations(int[] nums, int k) {
        // 先进行排序小的进行转换
        Arrays.sort(nums);

        int sum = getSum(nums, k);
        return sum;


    }
    private int getSum(int[] nums , int k) {
        int sum = 0;
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if ( nums[i] < 0 && k > 0){
                arr[i] = -nums[i];
                nums[i] = -nums[i];
                k--;
            }else{
                break;
            }
        }
        Arrays.sort(nums);
        if ( k < 1  ||( k > 0 && k % 2 == 0)){
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];
            }
            return sum;
        }

        if ( k > 0 && k % 2 == 1){
            sum -= nums[0];
            for (int i = 1; i < nums.length; i++) {
                sum += nums[i];
            }
            return sum;
        }
        return nums[0];
    }
}
