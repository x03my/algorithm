package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.List;

public class Subset {

    public static void main(String[] args) {
        Solution8 solution8 = new Solution8();
        List<List<Integer>> subsets = solution8.subsets(new int[]{1, 2, 3});
        System.out.println(subsets);
    }
}

/*
给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。

解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。



示例 1：

输入：nums = [1,2,3]
输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
示例 2：

输入：nums = [0]
输出：[[],[0]]
 */
class Solution8 {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        /*result.add(new ArrayList<>());*/
        backTrack(nums, 0);
        return result;
    }

    private void backTrack( int[] num , int index){
        // 收集每一个节点的结果
        result.add(new ArrayList<>(path));
        if( index >= num.length ){
            return;
        }
        for (int i = index; i < num.length; i++) {
            path.add(num[i]);
            backTrack(num, i + 1);
            path.remove(path.size() - 1);
        }
    }
}