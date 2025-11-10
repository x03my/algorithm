package com.xsy.algorithm.Greedy;

import org.springframework.boot.ansi.AnsiOutput;

import java.util.ArrayList;
import java.util.List;

/*
假设有打乱顺序的一群人站成一个队列，数组 people 表示队列中一些人的属性（不一定按顺序）。每个 people[i] = [hi, ki] 表示第 i 个人的身高为 hi ，前面 正好 有 ki 个身高大于或等于 hi 的人。

请你重新构造并返回输入数组 people 所表示的队列。返回的队列应该格式化为数组 queue ，其中 queue[j] = [hj, kj] 是队列中第 j 个人的属性（queue[0] 是排在队列前面的人）。
示例 1：

输入：people = [[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]
输出：[[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
解释：
编号为 0 的人身高为 5 ，没有身高更高或者相同的人排在他前面。
编号为 1 的人身高为 7 ，没有身高更高或者相同的人排在他前面。
编号为 2 的人身高为 5 ，有 2 个身高更高或者相同的人排在他前面，即编号为 0 和 1 的人。
编号为 3 的人身高为 6 ，有 1 个身高更高或者相同的人排在他前面，即编号为 1 的人。
编号为 4 的人身高为 4 ，有 4 个身高更高或者相同的人排在他前面，即编号为 0、1、2、3 的人。
编号为 5 的人身高为 7 ，有 1 个身高更高或者相同的人排在他前面，即编号为 1 的人。
因此 [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]] 是重新构造后的队列。
示例 2：

输入：people = [[6,0],[5,0],[4,0],[3,2],[2,2],[1,4]]
输出：[[4,0],[5,0],[2,2],[3,2],[1,4],[6,0]]

 */
public class LeetCode_406 {

    public static void main(String[] args) {
        Solution10 solution10 = new Solution10();
        int[][] ints = solution10.reconstructQueue(new int[][]{{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}});

    }
}


class Solution10 {
    public int[][] reconstructQueue(int[][] people) {
        // 先进行身高排序
        int[][] p = sortArr(people);
        List<Integer> h = new ArrayList<>();
        List<Integer> k = new ArrayList<>();
        for (int i = 0; i < people.length; i++) {
            h.add( p[i][1] , p[i][0]);
            k.add( p[i][1] , p[i][1]);
        }
        for (int i = 0; i < h.size(); i++) {
            p[i][0] = h.get(i);
            p[i][1] = k.get(i);
        }



        return p;
    }
    private int[][] sortArr(int[][] arr){
        // 先按照身高进行排序
        // 相同身高按照k排序
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if ( arr[j][0] == arr[j + 1][0]){
                    if ( arr[j][1] > arr[j + 1][1]){
                        // 当前的k 大于 下一个k
                        int row = arr[j][1];
                        arr[j][1] = arr[j + 1][1];
                        arr[j + 1][1] = row;
                    }
                }
                if ( arr[j][0] < arr[j + 1][0]){
                    int low = arr[j][0];
                    int row = arr[j][1];
                    arr[j][0] = arr[j + 1][0];
                    arr[j][1] = arr[j + 1][1];
                    arr[j + 1][0] = low;
                    arr[j + 1][1] = row;
                }
            }
        }
        return arr;
    }
}


