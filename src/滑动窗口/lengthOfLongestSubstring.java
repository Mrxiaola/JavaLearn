package 滑动窗口;

import java.util.HashSet;
import java.util.Set;

//给定一个字符串 s ，请你找出其中不含有重复字符的 最长 子串 的长度。
public class lengthOfLongestSubstring {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int max= 0;
        int l=0,r=0;
        Set<Character> set = new HashSet<>();

        while(l<s.length()){
            while (r<s.length() && !set.contains(s.charAt(r))){
                set.add(s.charAt(r));
                r++;
            }
            max = Math.max(r-l,max);
            set.remove(s.charAt(l));
            l++;
        }

        System.out.println(max);
    }
}
