package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PhoneStringCombinationAnd {

    public static void main(String[] args) {
        Solution3 solution3 = new Solution3();
        List<String> str = solution3.letterCombinations("23");
        System.out.println(str);


    }
}


/*
给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。

给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。

示例 1：
输入：digits = "23"
输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
示例 2：
输入：digits = ""
输出：[]
示例 3：

输入：digits = "2"
输出：["a","b","c"]
 */

class Solution3 {
    String[] str = {"","","abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    List<String> list = new ArrayList<>();
    List<String> result = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        // 当digits为空的时候，直接返回
        if(digits.equals("")){
            return result;
        }
        backTrack(digits, 0);
        return result;
    }


    // 当前的键
    private void backTrack(String digits , int index){
        // 判断是不是digits遍历结束了
       if( digits.length() == index){
           result.add(String.join("", list));
           return;
       }
        for (int i = 0; i < str[digits.charAt(index) - '0'].length(); i++) {
            list.add(str[digits.charAt(index) - '0'].charAt(i) + "");
            backTrack(digits, index + 1);
           /* System.out.println(result);*/
            // 依次跟换
            list.remove(list.size() - 1);
        }
    }


}