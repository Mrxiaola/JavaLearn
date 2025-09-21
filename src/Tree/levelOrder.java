package Tree;

//给你二叉树的根节点 root ，返回其节点值的 层序遍历 。 （即逐层地，从左到右访问所有节点）。

import java.util.ArrayList;
import java.util.List;

class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }


  //层序遍历 使用List来完成
public class levelOrder {
    public static void main(String[] args) {
        TreeNode root=new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        List<List<TreeNode>> res = new ArrayList<>();
        if(root==null){
            return;
        }

        List<TreeNode> cur = new ArrayList<>();
        cur.add(root);
        //为什么要使用深度复制 不复制的话 cur这个列表的值会变化 导致res中保存的值也随之变化
        res.add(new ArrayList<>(cur));

        while(!cur.isEmpty()){
            //当前层的节点数量
            int n = cur.size();
            for(int i=0;i<n;i++){
                TreeNode node = cur.remove(0);
                if(node.left!=null){
                    cur.add(node.left);
                }
                if(node.right!=null){
                    cur.add(node.right);
                }
            }
            //深度复制一次cur 不然cur发生变化 res中保存的cur也会变化
            res.add(new ArrayList<>(cur));
        }

        for(List<TreeNode> nodes:res){
            for(TreeNode n: nodes){
                System.out.print(n.val+" ");
            }
            System.out.println("");
        }
    }
}
