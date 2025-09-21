package dp问题;

//给你一个 只包含正整数 的 非空 数组 nums 。请你判断是否可以将这个数组分割成两个子集，使得两个子集的元素和相等。
//
//
//
//示例 1：
//
//输入：nums = [1,5,11,5]
//输出：true
//解释：数组可以分割成 [1, 5, 5] 和 [11] 。
//示例 2：
//
//输入：nums = [1,2,3,5]
//输出：false
//解释：数组不能分割成两个元素和相等的子集。
//

import java.util.ArrayList;
import java.util.List;

public class canPartition {
    public static void main(String[] args) {
        int[] nums = {2,2,2,2,2};

        List<Integer> list = new ArrayList<>();
        int n = nums.length;

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum+=nums[i];
        }

        if(sum%2!=0){
            System.out.println("false");
            return;
        }

        int target = sum/2;

        //dp[i]表示nums中存在和为i的子集 对前i个数字 是否存在和为j
        boolean[][] dp = new boolean[n][target+1];
        for(int i=0;i<n;i++){
            dp[i][0] = true;
            dp[i][nums[i]]=true;
        }
        //以上都是初始已知条件 即从0到n-1下标的前n项 都一定有和为0的子集 即空子集 第0项一定有何为nums[0]的子集
        //背包问题
        for(int i=1;i<n;i++){
            for(int j=1;j<=target;j++){
                if(j>=nums[i]){
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i]]; //前i项有和为j的子集 两种情况 1.前i-1项有和为j子集  2.前i-1项有和为j-nums[i]的子集
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        if(dp[n-1][target]==true){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }

    }
}
