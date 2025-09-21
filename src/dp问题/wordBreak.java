package dp问题;
//给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。
//
//注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。
//
//
//
//示例 1：
//
//输入: s = "leetcode", wordDict = ["leet", "code"]
//输出: true
//解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
//示例 2：
//
//输入: s = "applepenapple", wordDict = ["apple", "pen"]
//输出: true
//解释: 返回 true 因为 "applepenapple" 可以由 "apple" "pen" "apple" 拼接成。
//     注意，你可以重复使用字典中的单词。
//示例 3：
//
//输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
//输出: false

import java.util.ArrayList;
import java.util.List;

public class wordBreak {
    public static void main(String[] args) {
        String s = "catsandog";
        List<String> wordDict = new ArrayList<>();
        wordDict.add("cats");
        wordDict.add("dog");
        wordDict.add("sand");
        wordDict.add("and");
        wordDict.add("cat");


        int n = s.length();
        //dp[i]表示0-charat(i-1)符合要求
        boolean[] dp = new boolean[n+1];

        dp[0] = true;

        for(int i=1;i<n+1;i++){
            for(int j=0;j<=i;j++){
                //截取从下标j到i-1的部分
                String cur = s.substring(j,i);
                //dp[j]表示0-charat(j-1)符合要求
                if(wordDict.contains(cur) && dp[j]){
                    System.out.println(cur);
                    dp[i]=true;
                }
            }
        }

        if(dp[n]==true){
            System.out.println("true");
        }
    }
}
