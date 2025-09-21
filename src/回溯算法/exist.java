package 回溯算法;
//给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。
//
//单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。

public class exist {
    static int[][] dx = {{0,1},{0,-1},{1,0},{-1,0}};
    public static void main(String[] args) {
        char[][] board = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        String word = "ABCCED";

        //3行4列
        int m = board.length;
        int n = board[0].length;

        boolean used[][] = new boolean[m][n];

        for(int i=0;i<m;i++){
            for (int j = 0; j < n; j++) {
                if(bt(board,word,0,i,j,used)){
                    System.out.println("true");
                }
            }
        }
    }

    //6个参数
    public static boolean bt(char[][] board,String word,int index,int i,int j,boolean[][] used){
        if(index==word.length()){
            return true;
        }

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || used[i][j] || board[i][j] != word.charAt(index)) {
            return false;
        }

        //检测结果没有问题 那么把used置为true
        used[i][j]=true;
        //向四个方向去检测 有一个方向满足条件就返回true 否则继续检测其他方向
        for(int[] dir:dx){
            if(bt(board,word,index+1,i+dir[0],j+dir[1],used)){
                return true;
            }
        }
        used[i][j] = false;
        return false;
    }
}
