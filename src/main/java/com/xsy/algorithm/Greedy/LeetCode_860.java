package com.xsy.algorithm.Greedy;

public class LeetCode_860 {


    public static void main(String[] args) {
        Solution9 solution9 = new Solution9();
        System.out.println(solution9.lemonadeChange(new int[]{5, 5, 5, 10, 20}));

    }
}
class Solution9 {
    public boolean lemonadeChange(int[] bills) {
        if ( bills == null || bills.length == 0) return false;
        if ( bills[0] != 5) return false;
        // 记录钱的张数
        int[] money = new int[3];
        for (int i = 0; i < bills.length; i++) {
            if ( bills[i] == 5) {
                money[0]++;
            }
            if ( bills[i] == 10) {
                money[1]++;
            }
            money[2]++;

            // 找零判断
            if ( bills[i] != 5) {
                if ( money[0] * 5 + money[1] * 10 < bills[i] - 5){
                    return false;
                }
                // 进行找零
                if ( bills[i] == 10) {
                    if ( money[0] == 0) {
                        return false;
                    }
                    money[0]--;
                }
                if ( bills[i] == 20) {
                    if ( money[0] == 0) {
                        return false;
                    }
                    if ( money[1] == 0) {
                        if ( money[0] < 3) {
                            return false;
                        }
                        money[0] -= 3;
                    }else{
                        if ( money[0] == 0) {
                            return false;
                        }
                        money[0]--;
                        money[1]--;
                    }
                }
            }
        }
        return true;
    }
}