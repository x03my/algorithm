package com.xsy.algorithm.Dynamic;



/*



斐波那契数 （通常用 F(n) 表示）形成的序列称为 斐波那契数列 。该数列由 0 和 1 开始，后面的每一项数字都是前面两项数字的和。也就是：

F(0) = 0，F(1) = 1
F(n) = F(n - 1) + F(n - 2)，其中 n > 1
给定 n ，请计算 F(n) 。
 */

public class LeetCode_509 {

    public static void main(String[] args) {
        System.out.println(new Solution().fib(4));

    }
}

class Solution {
    public int fib(int n) {
        if ( n <= 1) return n;
        // n 的值等于前两个值之和

        int pre = 0 , next = 1 , num = 1;
        for (int i = 2; i < n ; i++) {
            pre = next;
            next = num;
            num = pre + next;
        }
        return num;
    }

//    public int fibNumber(int n){
//        if ( n <= 1){
//            return n;
//        }
//        return fibNumber(n - 1 ) + fibNumber(n - 2);
//    }
}
