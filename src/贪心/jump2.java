package 贪心;
//给定一个长度为 n 的 0 索引整数数组 nums。初始位置在下标 0。
//
//每个元素 nums[i] 表示从索引 i 向后跳转的最大长度。换句话说，如果你在索引 i 处，你可以跳转到任意 (i + j) 处：
//
//0 <= j <= nums[i] 且
//i + j < n
//返回到达 n - 1 的最小跳跃次数。测试用例保证可以到达 n - 1。

//示例 1:
//
//输入: nums = [2,3,1,1,4]
//输出: 2
//解释: 跳到最后一个位置的最小跳跃数是 2。
//     从下标为 0 跳到下标为 1 的位置，跳 1 步，然后跳 3 步到达数组的最后一个位置。
//示例 2:
//
//输入: nums = [2,3,0,1,4]
//输出: 2

import java.util.Scanner;

//jump1是问能否到达 jump2是问要跳几次
//每次都找跳到最远的距离 更新一次max
public class jump2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        in.close();

        String str2 = str.substring(1,str.length()-1);
        String[] strs = str2.split(",");
        int n = strs.length;
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i]=Integer.parseInt(strs[i]);
        }

        if(n==1){
            System.out.println(0);
            return;
        }


        int max = nums[0];
        int times=0;

        int n_max = 0;

       for(int cur=0;cur<n;cur++){
            //此轮的cur找到了此轮的max 说了第一跳能到的距离找完了 需要更新max
            if(cur==max){
                times++;
                max=n_max;
                //在max更新时判断一下 如果新的max大于等于n 说明再跳一下就能到达终点
            }
            n_max = Math.max(n_max,cur+nums[cur]);
            if(max>=n-1){
                times++;
                break;
            }
        }
        System.out.println(times);
        return;
    }
}
