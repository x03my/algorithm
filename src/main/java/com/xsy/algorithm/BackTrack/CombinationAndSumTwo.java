package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.Condition;

import static java.util.Arrays.sort;

public class CombinationAndSumTwo {


    public static void main(String[] args) {
        Solution5 solution5 = new Solution5();
        /*10,1,2,7,6,1,5*/
        List<List<Integer>> lists = solution5.combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8);
        System.out.println(lists);
    }
}



/*
给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。

candidates 中的每个数字在每个组合中只能使用 一次 。

注意：解集不能包含重复的组合。



示例 1:

输入: candidates = [10,1,2,7,6,1,5], target = 8,
输出:
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]
示例 2:

输入: candidates = [2,5,2,1,2], target = 5,
输出:
[
[1,2,2],
[5]
]
 */


class Solution5 {
    List<List<Integer>> superList = new ArrayList<>();
    List<Integer> list = new ArrayList<>();
    // 用于记录使用过数，做条件判断有重复数时是否继续使用, 0表示未使用，1表示已使用

    // 当前一个数字与当前数字相同时，并且arr数组中当前元素对应位置的前一个位置的值为0既在树层需要跳过此元素，否则在树枝，树枝不用去重
    int[] arr;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // 创建arr数组方便记录元素使用情况，便于去重
        arr = new int[candidates.length];
        // 对数组进行排序  方便去重
        Arrays.sort(candidates);
        System.out.println(Arrays.toString(candidates));
        backTrack(candidates, target, 0 , 0);
        return superList;
    }
    private void backTrack(int[] candidates, int target, int index , int sum){
        // 因为数组中的元素不能重复，所以递归时index + 1，保证不重复元素
        if( sum > target){
            return;
        }
        if( sum == target){
            superList.add(new ArrayList<>(list));
        }
        for (int i = index; i < candidates.length ; i++) {
            // 去重逻辑
            if( i >= 1 && candidates[i] == candidates[i - 1] && arr[i-1] == 0){
                continue;
            }
            list.add(candidates[i]);
            arr[i] = 1;
            backTrack(candidates, target, i + 1, sum += candidates[i]);
            sum -= candidates[i];
            arr[i] = 0;
            list.remove(list.size() - 1);
        }
    }
}
