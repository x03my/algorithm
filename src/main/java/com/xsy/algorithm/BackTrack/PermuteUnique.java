package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermuteUnique {
    public static void main(String[] args) {

        List<List<Integer>> lists = new Solution12().permuteUnique(new int[]{1, 1, 2});
        System.out.println(lists);

    }
}


/*
给定一个可包含重复数字的序列 nums ，按任意顺序 返回所有不重复的全排列。



示例 1：

输入：nums = [1,1,2]
输出：
[[1,1,2],
 [1,2,1],
 [2,1,1]]
示例 2：

输入：nums = [1,2,3]
输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 */



class Solution12 {
    private List<List<Integer>> superList = new ArrayList<>();
    private List<Integer> list = new ArrayList<>();
    int[] node;
    public List<List<Integer>> permuteUnique(int[] nums) {
        node = new int[nums.length];
        Arrays.sort(nums);
        backTrack(nums , node);
        return superList;
    }

    private void backTrack(int[] nums , int[] node) {

        if( list.size() == nums.length){
            superList.add(new ArrayList<>(list));
            return ;
        }

        for (int i = 0; i < nums.length; i++) {
            if( i > 0 && nums[i] == nums[i-1] && node[i-1] == 0) continue;
            if(node[i] == 1) continue;
            list.add(nums[i]);
            node[i] = 1;
            backTrack(nums , node);
            node[i] = 0;
            list.remove(list.size()-1);

        }
    }
}