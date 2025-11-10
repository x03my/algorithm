package com.xsy.algorithm.BackTrack;


import java.util.ArrayList;
import java.util.List;

// 恢复ip地址
public class RecoverIp {
    public static void main(String[] args) {

        Solution7 solution7 = new Solution7();
        List<String> strings = solution7.restoreIpAddresses("101023");
        System.out.println(strings);
    }
}

/*
有效 IP 地址 正好由四个整数（每个整数位于 0 到 255 之间组成，且不能含有前导 0），整数之间用 '.' 分隔。

例如："0.1.2.201" 和 "192.168.1.1" 是 有效 IP 地址，但是 "0.011.255.245"、"192.168.1.312" 和 "192.168@1.1" 是 无效 IP 地址。
给定一个只包含数字的字符串 s ，用以表示一个 IP 地址，返回所有可能的有效 IP 地址，这些地址可以通过在 s 中插入 '.' 来形成。你 不能 重新排序或删除 s 中的任何数字。你可以按 任何 顺序返回答案。

示例 1：

输入：s = "25525511135"
输出：["255.255.11.135","255.255.111.35"]
示例 2：

输入：s = "0000"
输出：["0.0.0.0"]
示例 3：

输入：s = "101023"
输出：["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
 */

class Solution7 {
    private List<String> list = new ArrayList<>();
    private List<String> ip = new ArrayList<>();
    public List<String> restoreIpAddresses(String s) {
        backTrack(s , 0);
        return list;
    }
    private void backTrack(String s , int index){
        if( s.length() == index && ip.size() == 4){
            list.add(String.join(".",ip));
        }
        for (int i = index; i < s.length() ; i++) {
            if( isIp(s,index, i)){
                ip.add(s.substring(index,i+1));
            }else{
                continue;
            }
            backTrack(s,i+1);
            ip.remove(ip.size()-1);
        }

    }

    private boolean isIp(String s , int start , int end){
        String str = s.substring(start,end+1);
        if( str.length() > 3 || Integer.parseInt(str) > 255){
            return false;
        }
        if(str.length() > 1 && str.charAt(0) == '0'){
            return false;
        }
        return true;
    }
}