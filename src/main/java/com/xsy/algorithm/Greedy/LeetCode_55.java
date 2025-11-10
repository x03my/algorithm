package com.xsy.algorithm.Greedy;

public class LeetCode_55 {


    public static void main(String[] args) {
        boolean b = new Solution4().canJump(new int[]{3, 2, 1, 0, 4});
        System.out.println(b);


    }
}


// 覆盖范围解题
class Solution4 {
    public boolean canJump(int[] nums) {
        if ( nums[0] == 0 && nums.length > 1){
            return false;
        }

        int index = 0,count;
        for (int i = 0; i < nums.length - 1; i++) {
            count = nums[i] + i;
            if( count > index){
                index = count;
            }
            if( count == i) return false;
            if( index >= nums.length - 1){
                return true;
            }
        }
        if( index >= nums.length - 1){
            return true;
        }
        return false;
    }
}