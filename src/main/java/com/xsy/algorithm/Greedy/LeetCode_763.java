package com.xsy.algorithm.Greedy;


/*
给你一个字符串 s 。我们要把这个字符串划分为尽可能多的片段，同一字母最多出现在一个片段中。例如，字符串 "ababcc" 能够被分为 ["abab", "cc"]，但类似 ["aba", "bcc"] 或 ["ab", "ab", "cc"] 的划分是非法的。

注意，划分结果需要满足：将所有划分结果按顺序连接，得到的字符串仍然是 s 。

返回一个表示每个字符串片段的长度的列表。



示例 1：
输入：s = "ababcbacadefegdehijhklij"
输出：[9,7,8]
解释：
划分结果为 "ababcbaca"、"defegde"、"hijhklij" 。
每个字母最多出现在一个片段中。
像 "ababcbacadefegde", "hijhklij" 这样的划分是错误的，因为划分的片段数较少。
示例 2：

输入：s = "eccbbbbdec"
输出：[10]
 */


import java.util.ArrayList;
import java.util.List;

public class LeetCode_763 {

    public static void main(String[] args) {
        Solution13 solution13 = new Solution13();
        List<Integer> list = solution13.partitionLabels("ababcbacadefegdehijhklij");
        System.out.println(list.toString());

    }
}
class Solution13 {

    private char[] arr;
    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        arr = s.toCharArray();
        int maxIndex = 0 , start = 0;
        for (int i = 0; i < arr.length; i++) {
            maxIndex = Math.max(indexOf(i), maxIndex);
            if ( maxIndex == i) {
                result.add(i + 1 - start);
                start = i + 1;
            }
        }
        return result;

    }
    private int indexOf(int start){
        for (int i = arr.length - 1; i >= start ; i--) {
            if ( arr[i] == arr[start]) {
                return i;
            }
        }

        return start;

    }
}