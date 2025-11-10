package com.xsy.algorithm.Dynamic;


/*
假设你正在爬楼梯。需要 n 阶你才能到达楼顶。

每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？


爬楼梯是前两个之和
 */

public class LeetCode_70 {
    public static void main(String[] args) {
        Solution1 solution1 = new Solution1();
        System.out.println(solution1.climbStairs(45));

    }
}

class Solution1 {
    public int climbStairs(int n) {

        int pre = 0 , next = 0 , num = 1;
        for (int i = 1; i <= n ; i++) {
            next = pre;
            pre = num;
            num = next + pre;
        }
        return num;


    }

//    private int climbStairsNumber(int n) {
//        if ( n <= 2) return n;
//        return climbStairsNumber(n - 1) +  climbStairsNumber(n - 2);
//    }


}
