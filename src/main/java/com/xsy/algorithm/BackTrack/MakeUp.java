package com.xsy.algorithm.BackTrack;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;




public class MakeUp {

    public static void main(String[] args) {
        Solution solution = new Solution();
        List<List<Integer>> combine = solution.combine(4, 2);
        System.out.println(combine);
    }
}

/*
给定两个整数 n 和 k，返回范围 [1, n] 中所有可能的 k 个数的组合。
你可以按 任何顺序 返回答案。
示例 1：
输入：n = 4, k = 2
输出：
[
  [2,4],
  [3,4],
  [2,3],
  [1,2],
  [1,3],
  [1,4],
]



示例 2：
输入：n = 1, k = 1
输出：[[1]]



 */


@Slf4j
class Solution {
    public static List<List<Integer>> superList = new ArrayList<>();
    public static List<Integer> list = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        backTrack(n, k, 1);
        return superList;
    }

    private void backTrack( int n , int k , int index){
        // 递归结束条件 当属性list集合的大小为指定k的大小将其存入superList中
        if ( list.size() == k){
            //当list集合的数据大小等于题目所设置的大小将其存储到共享变量的superList集合中
            // 创建副本赋值，直接使用add(list)添加superList会随着对list集合的改变将改变superList集合的数据
            superList.add(new ArrayList<>(list));
            return;
        }
        for (int i = index; i <= n; i++) {
            // 将当前元素添加到list集合中
            list.add(i);
            // 递归调用存入元素与结束条件判断
            backTrack(n, k, i + 1);
            // 使用回溯，依次改变不同位置的值
            list.remove(list.size() - 1);
        }
    }
}