package 数组;

//给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
//
//子数组是数组中元素的连续非空序列。

import java.util.HashMap;
import java.util.Map;

public class subarraySum {
    public static void main(String[] args) {
        int num[] = {1,2,3};
        int target = 3;

        int sum = 0;  //sum表示前i项的和

        int res = 0;

        //技巧性题目 map中保存的是从0开始 和为key的子序列的数量
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);

        for (int i = 0; i < num.length; i++) {
            sum = sum+num[i];
            if(map.containsKey(sum-target)){
                res = res + map.get(sum-target);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }

        System.out.println(res);
    }
}
