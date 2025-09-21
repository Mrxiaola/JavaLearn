package 回溯算法;
//给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。
//
//解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。

import java.util.ArrayList;
import java.util.List;

public class subsets {
    public static void main(String[] args) {
        int[] nums={1,2,3};

        List<List<Integer>>res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();

        backtrack(res,cur,nums,0);

        for(List<Integer> list:res){
            if(list.isEmpty()){
                System.out.print("*");
            }
            else{
                for(Integer i:list){
                    System.out.print(i+"*");
                }
            }

            System.out.println();
        }
    }

    public static void backtrack(List<List<Integer>>res,List<Integer> cur ,int[] nums,int index){
        if(index==nums.length){
            res.add(new ArrayList<>(cur));
            return;
        }

        cur.add(nums[index]);
        backtrack(res,cur,nums,index+1);
        cur.remove(cur.size()-1);

        backtrack(res,cur,nums,index+1);
    }
}
