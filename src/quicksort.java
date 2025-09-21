import java.util.Scanner;

public class quicksort {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int n = in.nextInt();
        int[] num = new int[n];

        for (int i = 0; i < n; i++) {
            num[i] = in.nextInt();
        }

        qs2(num,0,n-1);
        for (int i = 0; i < n; i++) {
            System.out.print(num[i]+" ");
        }

    }

    private static void qs(int num[],int left,int right){
        if(left >= right){
            return;
        }

        int l = left;
        int r = right;

        //取第一个数字为中间值
        int tem = num[left];
        while (l<r){
            while(l<r && num[r] > tem){
                r--;
            }
            //如何理解这里的判断  当右边开始找到第一个小于tem的数时 把它放在起始点l的位置 然后开始找新的l起始点 因为第一个被替换的位置一定是l开始的0的位置
            if(l < r){
                num[l] = num[r];
                l++;
            }
            while (l<r && num[l] <= tem){
                l++;
            }
            if(l < r){
                num[r] = num[l];
                r--;
            }
        }
        num[l] = tem; // 将基准值放到正确的位置
        qs(num, left, l - 1); // 递归排序左半部分
        qs(num, l + 1, right); // 递归排序右半部分
    }

    //快速排序的写法
    private static void qs2(int num[],int left,int right){
        //只有两种情况 left==right 或者 left==right+1
        //退出条件 只有当一个区间完全
        if(left >= right){
            return;
        }

        int l = left;
        int r = right;
        int pivot = num[left+(right-left)/2];

        while(l<r){
            while(num[l]<pivot){
                l++;
            }
            while(num[r]>pivot){
                r--;
            }
            if(l<=r){
                swap(num,l,r);
                r--;
                l++;
            }
        }
        qs2(num,left,r);
        qs2(num,l,right);
    }
    private static void swap(int[] num,int a,int b){
        int cur = num[a];
        num[a]=num[b];
        num[b]=cur;
    }
}
