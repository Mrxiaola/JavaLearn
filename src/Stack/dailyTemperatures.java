package Stack;

//给定一个整数数组 temperatures ，表示每天的温度，返回一个数组 answer ，其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。如果气温在这之后都不会升高，请在该位置用 0 来代替。
//
//
//
//示例 1:
//
//输入: temperatures = [73,74,75,71,69,72,76,73]
//输出: [1,1,4,2,1,1,0,0]
//示例 2:
//
//输入: temperatures = [30,40,50,60]
//输出: [1,1,1,0]
//示例 3:
//
//输入: temperatures = [30,60,90]
//输出: [1,1,0]

import java.util.ArrayDeque;
import java.util.Deque;

//单调栈的使用
public class dailyTemperatures {
    public static void main(String[] args) {
        int nums[] = {73,74,75,71,69,72,76,73};

        int n = nums.length;
        int res[] = new int[n];
        //stack里面存放温度还是下标呢？
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i=0;i<n;i++){
            //当栈不为空并且栈顶元素小于nums[i]时 把栈顶元素出栈
            while(!stack.isEmpty()&&nums[i]>nums[stack.peek()]){
                int cur = stack.pop();
                res[cur] = i-cur;
            }
            stack.push(i);
        }
        for (int i = 0; i < n; i++) {
            System.out.print(res[i]+" ");
        }
    }
}
