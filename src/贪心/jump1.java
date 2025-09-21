package 贪心;

import java.util.Scanner;

//给你一个非负整数数组 nums ，你最初位于数组的 第一个下标 。数组中的每个元素代表你在该位置可以跳跃的最大长度。
//
//判断你是否能够到达最后一个下标，如果可以，返回 true ；否则，返回 false 。
//

//示例 1：
//
//输入：nums = [2,3,1,1,4]
//输出：true
//解释：可以先跳 1 步，从下标 0 到达下标 1, 然后再从下标 1 跳 3 步到达最后一个下标。
//示例 2：
//
//输入：nums = [3,2,1,0,4]
//输出：false
//解释：无论怎样，总会到达下标为 3 的位置。但该下标的最大跳跃长度是 0 ， 所以永远不可能到达最后一个下标。
public class jump1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        in.close();

        String str2 = str.substring(1,str.length()-1);
        String[] strs = str2.split(",");
        int n = strs.length;
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i]=Integer.parseInt(strs[i]);
        }

        //当前浏览的格子
        int cur=0;
        int max=nums[0];

        //每走一步都更新一次能走到的最大位置 如果这之中有个位置能够到达终点 说明是可行的
        while(cur<max){
            if(max>=n-1){
                System.out.println("true");
                return;
            }

            max=Math.max(max,cur+nums[cur]);
            cur++;
        }
        System.out.println("false");
    }
}
