package 多维DP;

//给你一个字符串 s，找到 s 中最长的回文子串。

import java.util.Arrays;

public class longestPalindrome {
    public static void main(String[] args) {
        String s = "babad";

        int n = s.length();

        int l=0; //l r 用来记录子串左右位置 max记录最大值
        int r=0;
        int max=0;

        //表示ij为回文子串 公式方法
        boolean[][] dp = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i],true);
        }

        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                //如果dp[i+1][j-1]存在
                if(i<n-1&&j>0){
                    dp[i][j] = dp[i+1][j-1] && (s.charAt(i) == s.charAt(j));
                }else{
                    dp[i][j] = (s.charAt(i) == s.charAt(j));
                }

                if(dp[i][j]){
                    if(max<j-i){
                        max = j-i;
                        l=i;
                        r=j;
                    }
                }
            }
        }

        System.out.println(s.substring(l,r+1));
    }
}
