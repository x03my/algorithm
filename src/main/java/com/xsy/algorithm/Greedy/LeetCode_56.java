package com.xsy.algorithm.Greedy;

/*
https://leetcode-cn.com/problems/merge-intervals/


以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。



示例 1：

输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
输出：[[1,6],[8,10],[15,18]]
解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
示例 2：

输入：intervals = [[1,4],[4,5]]
输出：[[1,5]]
解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。
示例 3：

输入：intervals = [[4,7],[1,4]]
输出：[[1,7]]
解释：区间 [1,4] 和 [4,7] 可被视为重叠区间。
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode_56 {

    public static void main(String[] args) {
        int[][] merge = new Solution14().merge(new int[][]{{1, 4}, {4, 5}});
        System.out.println(merge);
    }
}


class Solution14 {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals , (a , b) ->{
            if ( a[0] != b[0]){
                // 升序
                return Long.compare(a[0] , b[0]);
            }else{
                // 升序
                return Long.compare(a[1] , b[1]);
            }
        });

        List<Integer> startIndex = new ArrayList<>();
        List<Integer> endIndex = new ArrayList<>();
        int openIndex = intervals[0][0];
        int maxIndex = intervals[0][1];
        if ( intervals.length == 1){
            startIndex.add(openIndex);
            endIndex.add(maxIndex);
        }

        for (int i = 1; i < intervals.length; i++) {
            if ( intervals[i][0] <= maxIndex){
                maxIndex = Math.max(maxIndex , intervals[i][1]);
                if ( i == intervals.length - 1){
                    startIndex.add(openIndex);
                    endIndex.add(maxIndex);
                }
            }else{
                startIndex.add(openIndex);
                endIndex.add(maxIndex);
                // 更改位置
                if ( i == intervals.length - 1){
                    startIndex.add(intervals[i][0]);
                    endIndex.add(intervals[i][1]);
                }
                openIndex = intervals[i][0];
                maxIndex = intervals[i][1];
            }
        }
        int[][] arr = new int[startIndex.size()][2];
        for (int i = 0; i < startIndex.size(); i++) {
            arr[i][0] = startIndex.get(i);
            arr[i][1] = endIndex.get(i);
        }
        return arr;
    }
}

