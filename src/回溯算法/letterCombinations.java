package 回溯算法;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class letterCombinations {
    static char[][] n1 ={{'a','b','c'},{'d','e','f'},{'g','h','i'},{'j','k','l'},{'m','n','o'},{'p','q','r','s'},{'t','u','v'},{'w','x','y','z'}};
    public static void main(String[] args) {

        String digits = "23";
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        backtrack(res,sb,0,digits);

        for(String s: res){
            System.out.println(s);
        }
    }

    public static void backtrack(List<String> res, StringBuilder bs, int n, String digits){
        if(n==digits.length()){
            res.add(bs.toString());
            return;
        }

        //找到当前位置数字对应的字符编码数组

        char[] cur = n1[digits.charAt(n)-'2'];
        for(int i=0;i<cur.length;i++){
            bs.append(cur[i]);
            backtrack(res,bs,n+1,digits);
            bs.deleteCharAt(bs.length()-1);
        }
    }
}
