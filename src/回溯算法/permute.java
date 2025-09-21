package 回溯算法;
//给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。

import java.util.ArrayList;
import java.util.List;

public class permute {
    public static void main(String[] args) {
        int nums[] = {1,2,3,5};

        List<List<Integer>>res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        int[] used = new int[nums.length];

        backtrack(res,cur,used,nums);

        for(List<Integer> list:res){
            for(Integer i:list){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }

    //回溯算法
    public static void backtrack(List<List<Integer>>res,List<Integer> cur ,int[] used,int[] nums){
        if(cur.size()==nums.length){
            res.add(new ArrayList<>(cur));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]==1){
                continue;
            }
            cur.add(nums[i]);
            used[i]=1;
            backtrack(res,cur,used,nums);
            cur.remove(cur.size()-1);
            used[i]=0;
        }
    }
}
