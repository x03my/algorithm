package com.xsy.algorithm.Greedy;

import java.util.Arrays;

public class LeetCode_455 {
    public static void main(String[] args) {

        int contentChildren = new Solution().findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1});
        System.out.println(contentChildren);
    }
}

/*
假设你是一位很棒的家长，想要给你的孩子们一些小饼干。但是，每个孩子最多只能给一块饼干。

对每个孩子 i，都有一个胃口值 g[i]，这是能让孩子们满足胃口的饼干的最小尺寸；并且每块饼干 j，都有一个尺寸 s[j] 。如果 s[j] >= g[i]，我们可以将这个饼干 j 分配给孩子 i ，这个孩子会得到满足。你的目标是满足尽可能多的孩子，并输出这个最大数值

 */


class Solution {
    public int findContentChildren(int[] g, int[] s) {  // g是胃  s是饼干
        // 先排序
        Arrays.sort(g);
        Arrays.sort(s);
        int i = g.length - 1 , j = s.length - 1, count = 0;
        while (i >= 0 && j >= 0) {
            // 饼干满足孩子
            if ( g[i] <= s[j]){
                count++;
                i--;
                j--;
            }else{
                // 饼干不满足孩子
                i--;
            }

        }
        return count;

    }
}

