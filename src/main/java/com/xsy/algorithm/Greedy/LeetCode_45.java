package com.xsy.algorithm.Greedy;

import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.IdUtil;

public class LeetCode_45 {
    public static void main(String[] args) {

      /*  long workerId = NetUtil.ipv4ToLong(NetUtil.getLocalhostStr()) % 32;
        System.out.println(workerId);
        long datacenterId = 1;
        System.out.println(IdUtil.createSnowflake(workerId, datacenterId).nextId());*/
        int jump = new Solution5().jump(new int[]{2, 3, 1, 1, 4});
        System.out.println(jump);

    }
}

class Solution5 {
    public int jump(int[] nums) {
        if( nums.length == 1) return 0;
        int index = 0 , count = 0 , next = 0;
        for (int i = 0; i < nums.length; i++) {
            // 下一步到的最大索引
            next = Math.max(next,i + nums[i]);
            //index = Math.max(index,i + nums[i]);
            if( i == index){
                if ( index < nums.length - 1){
                    count++;
                    index = next;
                }else{
                    return count;
                }
            }
        }
        return count;

    }
}

