package Stack;

//给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。
//
//有效字符串需满足：
//
//左括号必须用相同类型的右括号闭合。
//左括号必须以正确的顺序闭合。
//每个右括号都有一个对应的相同类型的左括号。

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class isValid {
    public static void main(String[] args) {
        String s = "({[})";

        int n=s.length();

        //用Queue可以使用stack对应的功能
        Deque<Character> stack = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                stack.push(ch);
            }
            if(ch==')'){
                if(stack.isEmpty()){
                    System.out.println("false");
                    return;
                }
                char cur = stack.pop();
                if(cur!='('){
                    System.out.println("false");
                    return;
                }
            }
            if(ch==']'){
                if(stack.isEmpty()){
                    System.out.println("false");
                    return;
                }
                char cur = stack.pop();
                if(cur!='['){
                    System.out.println("false");
                    return;
                }
            }
            if(ch=='}'){
                if(stack.isEmpty()){
                    System.out.println("false");
                    return;
                }
                char cur = stack.pop();
                if(cur!='{'){
                    System.out.println("false");
                    return;
                }
            }

        }
        System.out.println("true");
        return;
    }
}
