package 回溯算法;

//给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。
//
//
//
//示例 1：
//
//输入：s = "aab"
//输出：[["a","a","b"],["aa","b"]]
//示例 2：
//
//输入：s = "a"
//输出：[["a"]]

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class partition {
    public static void main(String[] args) {
        //先用dp方法 求出所有的回文子串位置

        String s = "aabb";
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],true);
        }


        for(int i=n-1;i>=0;i--){
            for(int j=i+1;j<n;j++){
                dp[i][j] = dp[i+1][j-1] && s.charAt(i)==s.charAt(j);
            }
        }

        List<List<String>> res = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        bt(res,cur,dp,0,s);

        for(List<String> l:res){
            for(String str:l){
                System.out.print(str+" ");
            }
            System.out.println();
        }

    }

    public static void bt(List<List<String>> res,List<String> cur,boolean[][]dp , int i, String s){
        if(i==s.length()){
            res.add(new ArrayList<>(cur));
            return;
        }

        for(int j=i;j<s.length();j++){
            //这是一个筛选条件 只有符合这种情况的子串才会进行回溯算法
            if(dp[i][j]){
                cur.add(s.substring(i,j+1));
                bt(res,cur,dp,j+1,s);
                cur.remove(cur.size()-1);
            }
        }
    }
}
