package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetTwo {
    public static void main(String[] args) {
        Solution9 solution9 = new Solution9();
        List<List<Integer>> lists = solution9.subsetsWithDup(new int[]{1, 2, 2});
        System.out.println(lists);
    }
}

/*
给你一个整数数组 nums ，其中可能包含重复元素，请你返回该数组所有可能的 子集（幂集）。

解集 不能 包含重复的子集。返回的解集中，子集可以按 任意顺序 排列。



示例 1：

输入：nums = [1,2,2]
输出：[[],[1],[1,2],[1,2,2],[2],[2,2]]
示例 2：

输入：nums = [0]
输出：[[],[0]]
 */

class Solution9 {
    private List<List<Integer>> result = new ArrayList<>();
    private List<Integer> path = new ArrayList<>();
    private int[] node;
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        node = new int[nums.length];
        Arrays.sort(nums);
        backTrack(nums , 0);
        return result;
    }

    private void backTrack( int [] num , int index){
        result.add(new ArrayList<>(path));
        if( index >= num.length){
            return;
        }
        for (int i = index; i < num.length ; i++) {
            if(i> 0 && num[i] == num[i - 1] && node[i - 1] == 0){
                continue;
            }
            path.add(num[i]);
            node[i] = 1;
            backTrack(num , i + 1);
            node[i] = 0;
            path.remove(path.size() - 1);
        }
    }
}