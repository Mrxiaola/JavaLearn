package dp问题;

//给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。
//
//计算并返回可以凑成总金额所需的 最少的硬币个数 。如果没有任何一种硬币组合能组成总金额，返回 -1 。
//
//你可以认为每种硬币的数量是无限的。

import java.util.Scanner;

public class coinChange {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        in.close();

        int[] dp = new int[n+1];
        int[] coin = {2,5};
        dp[0]=0;
        for(int i=1;i<=n;i++){
            dp[i]=-1;
        }

        //dp[i]的值等于dp[i-1]+1 dp[i-2]+1 dp[i-5]+1中最小的那个
        //从1开始 dp0的值固定是0
        for (int i = 1; i <= n; i++) {
            dp[i]=Integer.MAX_VALUE;
            for(int j=0;j<coin.length;j++){
                //i-coin[j]存在解的情况下
                if(i>=coin[j] && dp[i-coin[j]]!=-1){
                    dp[i] = Math.min(dp[i],dp[i-coin[j]]+1);
                }
            }
            if(dp[i]==Integer.MAX_VALUE){
                dp[i]=-1;
            }
        }
        System.out.println(dp[n]);
    }
}
