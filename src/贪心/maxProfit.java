package 贪心;
//给定一个数组 prices ，它的第 i 个元素 prices[i] 表示一支给定股票第 i 天的价格。
//
//你只能选择 某一天 买入这只股票，并选择在 未来的某一个不同的日子 卖出该股票。设计一个算法来计算你所能获取的最大利润。
//
//返回你可以从这笔交易中获取的最大利润。如果你不能获取任何利润，返回 0 。

//输入：[7,1,5,3,6,4]
//输出：5

import java.util.Scanner;

public class maxProfit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        in.close();

        String str2 = str.substring(1,str.length()-1);
        String[] strs = str2.split(",");
        int n = strs.length;
        int[] money = new int[n];
        for(int i=0;i<n;i++){
            money[i]=Integer.parseInt(strs[i]);
        }

        int max = 0;
        int lowest = money[0];

        for(int i=1;i<n;i++){
            lowest=Math.min(lowest,money[i]);
            max=Math.max(max,money[i]-lowest);
        }
        System.out.println(max);
    }
}
