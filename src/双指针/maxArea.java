package 双指针;

//给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。
//
//找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。
//
//返回容器可以储存的最大水量。
//
//说明：你不能倾斜容器。

public class maxArea {
    public static void main(String[] args) {
        int height[] = {1,8,6,2,5,4,8,3,7};

        int l = 0;
        int r = height.length-1;
        int max = 0;

        //每次移动低的那一边 直到l r相遇 求每次的值比较最大值

        while(l<r){
            int cur_h = Math.min(height[l],height[r]);
            max = Math.max(max,cur_h*(r-l));
            if(height[l]<height[r]){
                l++;
            }else{
                r--;
            }
        }
        System.out.println(max);
    }
}
