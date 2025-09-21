package 回溯算法;
//数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。
//
//
//
//示例 1：
//
//输入：n = 3
//输出：["((()))","(()())","(())()","()(())","()()()"]
//示例 2：
//
//输入：n = 1
//输出：["()"]

import java.util.ArrayList;
import java.util.List;

//不要去细想递归的过程 注重于每一步在做什么
public class generateParenthesis {
    public static void main(String[] args) {
        List<String> res = new ArrayList<>();
        int n = 3;
        StringBuilder sb = new StringBuilder();
        backtracking(res,sb,0,0,n);

        for(String s:res){
            System.out.println(s);
        }
    }

    public static void backtracking(List<String> res,StringBuilder sb,int left,int right,int n){
        if(left+right==n*2){
            res.add(sb.toString());
            return;
        }

        if(left<n){
            sb.append("(");
            backtracking(res,sb,left+1,right,n);
            sb.deleteCharAt(sb.length()-1);
        }

        if(right<left){
            sb.append(")");
            backtracking(res,sb,left,right+1,n);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
