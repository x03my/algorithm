package com.xsy.algorithm.BackTrack;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class CombinationSum {


    public static void main(String[] args) {
        Solution4 solution4 = new Solution4();
        List<List<Integer>> lists = solution4.combinationSum(new int[]{2, 2, 3, 3, 5}, 8);
        System.out.println(lists);
    }
}

/*
给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。

candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。

对于给定的输入，保证和为 target 的不同组合数少于 150 个。



示例 1：

输入：candidates = [2,3,6,7], target = 7
输出：[[2,2,3],[7]]
解释：
2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
7 也是一个候选， 7 = 7 。
仅有这两种组合。
示例 2：

输入: candidates = [2,3,5], target = 8
输出: [[2,2,2,2],[2,3,3],[3,5]]
示例 3：

输入: candidates = [2], target = 1
输出: []



 */


class Solution4 {
    private List<List<Integer>> superList = new ArrayList<>();
    private List<Integer> list = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // 首先对其传入数组去重
        LinkedHashSet<Integer> inter = new LinkedHashSet<>();
        for (int i : candidates) {
            inter.add(i);
        }
        // 再将去重的set集合转为int数组
        int[] arr = new int[inter.size()];
        for (int i = 0; i < inter.size(); i++) {
            arr[i] = inter.toArray(new Integer[0])[i];
        }
        backTrack(arr , target, 0, 0);


        return superList;
    }

    private void backTrack(int[] candidates, int target, int index , int sum) {
        if( sum > target) {
            // 若当前集合的和大于题目则return
            return;
        }
        if( sum == target) {
            // 当前集合的和与题目一直则记录
            superList.add(new ArrayList<>(list));
            return;
        }

        for (int i = index; i < candidates.length && sum < target; i++) {
            list.add(candidates[i]);
            // 计算当前集合的和
            sum += candidates[i];
            // 因为数字可以重复使用，且不能出现重复组合既下一次递归index可以为当前下标不能为前面的下标，
            // 如果为前面下标则会出现重复的组合
            backTrack(candidates, target, i, sum);
            // 开始回溯，回溯时需要减去当前的值，并从集合中移除当前值
            sum -= candidates[i];
            list.remove(list.size() - 1);
        }


    }
}