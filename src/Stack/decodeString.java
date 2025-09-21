package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class decodeString {
    public static void main(String[] args) {
        String s1 = "3[a2[c]]";

        Deque<String> stack = new ArrayDeque<>();
        Deque<Integer> nums = new ArrayDeque<>();

        StringBuffer cur =new StringBuffer();
        int num = 0;

        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)>='0'&&s1.charAt(i)<='9'){
                num = num * 10 + (s1.charAt(i)-'0');
            }

            if(s1.charAt(i)=='['){
                nums.push(num);
                num = 0;
                stack.push(cur.toString());
                cur.delete(0, cur.length());
            }
            if(s1.charAt(i)>='a'&&s1.charAt(i)<='z'){
                 cur.append(s1.charAt(i));
            }
            if(s1.charAt(i)==']'){
                String tem = cur.toString();
                cur.delete(0, cur.length());
                cur.append(stack.pop());
                int count = nums.pop();
                for(int j=0;j<count;j++){
                    cur.append(tem);
                }
            }
        }
        System.out.println(cur.toString());
    }
}
