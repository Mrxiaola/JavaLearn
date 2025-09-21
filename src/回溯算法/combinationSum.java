package 回溯算法;

import java.util.ArrayList;
import java.util.List;

//给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。
//
//candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。
//
//对于给定的输入，保证和为 target 的不同组合数少于 150 个。
//
//
//
//示例 1：
//
//输入：candidates = [2,3,6,7], target = 7
//输出：[[2,2,3],[7]]
//解释：
//2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
//7 也是一个候选， 7 = 7 。
//仅有这两种组合。
//示例 2：
//
//输入: candidates = [2,3,5], target = 8
//输出: [[2,2,2,2],[2,3,3],[3,5]]
//示例 3：
//
//输入: candidates = [2], target = 1
//输出: []
public class combinationSum {
    public static void main(String[] args) {
        //本题的重点 在于可以重复选择每个数组 因此应该从最小的数字开始 尽可能多的选择同样的数字 这样再选择新数字时 就不应该再选择已经选择过的数字
        int nums[] = {2,3,6,7};
        int target = 7;

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();

        backtrack(nums,0,res,cur,target);

        for(List<Integer> l :res){
            for(Integer i:l){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }

    public static void backtrack(int[] nums,int start,List<List<Integer>> res,List<Integer> cur,int target){
        if(target==0){
            res.add(new ArrayList<>(cur));
            return;
        }

        //确定每一次的选择有多少选项 是n选1还是i选1
        for(int i=start;i<nums.length;i++){
            //说明再加入这个值就超过target了
            if(nums[i]>target){
                break;
            }

            cur.add(nums[i]);
            backtrack(nums,i,res,cur,target-nums[i]);
            cur.remove(cur.size()-1);
        }
    }


}
