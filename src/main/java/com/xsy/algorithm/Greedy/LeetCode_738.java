package com.xsy.algorithm.Greedy;

import java.util.ArrayList;
import java.util.List;

public class LeetCode_738 {

    public static void main(String[] args) {

        Solution15 solution15 = new Solution15();
        int i = solution15.monotoneIncreasingDigits(100);
        System.out.println(i);
    }
}

class Solution15 {
    public int monotoneIncreasingDigits(int n) {

        List<Integer> list = new ArrayList<>();
        while( n > 0){
            list.add( n % 10);
            n /= 10;
        }
        for (int i = 0; i < list.size() - 1; i++) {
            // 递增中断
            if ( list.get(i) < list.get(i + 1)){
                list.set(i , 9);
                list.set(i + 1 , list.get(i + 1) - 1);
                for (int j = 0; j < i ; j++) {
                    list.set(j , 9);
                }
            }
        }

        int result = 0;
        for (int i = list.size() - 1; i >= 0 ; i--) {
            result = result * 10 + list.get(i);
        }
        return result;
    }
}
