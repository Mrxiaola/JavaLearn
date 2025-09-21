package dp问题;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//给定一个非负整数 numRows，生成「杨辉三角」的前 numRows 行。
//
//在「杨辉三角」中，每个数是它左上方和右上方的数的和。
public class YHtriangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.close();

        List<List<Integer>> res = new ArrayList<>();

        //用到了一个二维数组的一个上三角部分
        int[][] dp = new int[n][n];

        for(int i=0;i<n;i++){
            List<Integer> cur = new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                    dp[i][j]=1;
                }else{
                    dp[i][j] = dp[i-1][j]+dp[i-1][j-1];
                }
                cur.add(dp[i][j]);
            }
            res.add(cur);
        }

        for(List<Integer> l:res){
            for(Integer i : l){
                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }
}
