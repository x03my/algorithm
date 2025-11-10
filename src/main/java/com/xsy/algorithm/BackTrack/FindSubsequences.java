package com.xsy.algorithm.BackTrack;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/*

查找子序列
 */
public class FindSubsequences {
    public static void main(String[] args) {
        Solution10 solution10 = new Solution10();
        List<List<Integer>> subsequences = solution10.findSubsequences(new int[]{1, 2, 3, 4,5,6,7,8,9,10,1,1,1,1,1});
        System.out.println(subsequences);

    }
}

/*
给你一个整数数组 nums ，找出并返回所有该数组中不同的递增子序列，递增子序列中 至少有两个元素 。你可以按 任意顺序 返回答案。

数组中可能含有重复元素，如出现两个整数相等，也可以视作递增序列的一种特殊情况。



示例 1：

输入：nums = [4,6,7,7]
输出：[[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
示例 2：

输入：nums = [4,4,3,2,1]
输出：[[4,4]]
 */


class Solution10 {
    List<List<Integer>> superList = new ArrayList<>();
    List<Integer> list = new ArrayList<>();

    public List<List<Integer>> findSubsequences(int[] nums) {

        backTrack(nums , 0);
        return superList;

    }
    private void backTrack(int[] nums , int index){
        if( list.size() >= 2){
            superList.add(new ArrayList<>(list));
        }
        HashSet<Integer> set = new HashSet<>();
        for (int i = index; i < nums.length; i++) {
            // 判断同一层中当前元素是否重复，重复则不添加，判断list集合的前一个元素是否小于当前元素
            if (list.size() > 0 && list.get(list.size() - 1) > nums[i] || set.contains(nums[i])) {
                continue;
            }
            set.add(nums[i]);
            list.add(nums[i]);
            backTrack(nums , i+1);
            list.remove(list.size()-1);
        }
    }
}
