package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.List;

public class CutApartString {

    public static void main(String[] args) {
        Solution6 solution6 = new Solution6();
        List<List<String>> aab = solution6.partition("aaawertyui");
        System.out.println(aab);

    }
}

/*
给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。


示例 1：

输入：s = "aab"
输出：[["a","a","b"],["aa","b"]]
示例 2：

输入：s = "a"
输出：[["a"]]
 */
class Solution6 {
    private List<List<String>> superList = new ArrayList<>();
    private List<String> list = new ArrayList<>();
    public List<List<String>> partition(String s) {

        backTrack(s , 0);

        return superList;
    }


    private void backTrack(String s , int index){
        // 分割到最后一个，当为回文才继续递归
        if( s.length() == index){
            superList.add(new ArrayList<>(list));
            return;
        }

        for (int i = index; i < s.length(); i++) {
            if (isPalindrome(s , index , i)){
                // 是则将其加入
                list.add(s.substring(index , i+1));
            }else{
                continue;
            }

            backTrack(s , i+1);
            list.remove(list.size()-1);

        }

    }
    // 判断是不是回文串
    private boolean isPalindrome(String s , int start , int end){
        while (start < end) {
            if(s.charAt(start) != s.charAt(end))
                return false;

            start++;
            end--;
        }

        return true;
    }
}

