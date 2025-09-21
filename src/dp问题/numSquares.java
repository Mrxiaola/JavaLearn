package dp问题;
//给你一个整数 n ，返回 和为 n 的完全平方数的最少数量 。
//完全平方数 是一个整数，其值等于另一个整数的平方；换句话说，其值等于一个整数自乘的积。例如，1、4、9 和 16 都是完全平方数，而 3 和 11 不是。

//示例 1：
//
//输入：n = 12
//输出：3
//解释：12 = 4 + 4 + 4
//示例 2：
//
//输入：n = 13
//输出：2
//解释：13 = 4 + 9

import java.util.Scanner;

public class numSquares {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        in.close();

        //dp[i]表示数字i的最小平方和的数字个数
        int[] dp =new int[n+1];
        dp[0] = 0;

        for(int i=1;i<=n;i++){
            dp[i] = Integer.MAX_VALUE;
            //为什么可以从1开始 而不是从0开始 如果i本身是一个完全平方数 那么i-j*j一定会有等于0的情况 此时就不需要判断j=0的情况了 这样还能防止dp[i]+1越界 而且判断dp[i]和dp[i]+1的大小没必要
            for(int j=1;i-j*j>=0;j++){
                dp[i] = Math.min(dp[i],dp[i-j*j]+1);
            }
        }
        System.out.println(dp[n]);
    }
}
