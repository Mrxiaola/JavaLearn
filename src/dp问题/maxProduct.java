package dp问题;

//给你一个整数数组 nums ，请你找出数组中乘积最大的非空连续 子数组（该子数组中至少包含一个数字），并返回该子数组所对应的乘积。
//
//测试用例的答案是一个 32-位 整数。
//
//
//
//示例 1:
//
//输入: nums = [2,3,-2,4]
//输出: 6
//解释: 子数组 [2,3] 有最大乘积 6。
//示例 2:
//
//输入: nums = [-2,0,-1]
//输出: 0
//解释: 结果不能为 2, 因为 [-2,-1] 不是子数组。
public class maxProduct {
    public static void main(String[] args) {
        //乘积里面带有负数 维护两个dp 这样我们就可以在这个值为负数时
        int[] num1={2,3,-2,4};
        int[] num2={-2,0,-1};

        int n = num1.length;

        //max表示循环中前一位的子数组最大乘积 min表示前一位子数组的最小乘积
        //如果num1[i]为正数 则不用交换max和min
        //如果num1[i]为负数
        int max=num1[0];
        int min=num1[0];
        int res = num1[0];

        for (int i = 1; i < n; i++) {
            if(num1[i]<0){
                int tem = max;
                max=min;
                min=tem;
            }

            max = Math.max(num1[i],max*num1[i]);
            min = Math.min(num1[i],min*num1[i]);
            res = Math.max(max,res);
        }
        System.out.println(res);
    }
}
