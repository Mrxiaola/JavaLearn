package 贪心;

import java.util.Scanner;

public class partitionLabels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        scanner.close();

        //记录每个字母最后出现的位置
        int[] last = new int[26];

        for(int i=0;i<str.length();i++){
            int index = str.charAt(i)-'a';
            last[index]=i;
        }

        int left=0;
        int right=0;
        int max=last[str.charAt(0)-'a'];

        while(right<str.length()-1){
            if(right==max){
                System.out.println(str.substring(left,right+1));
                left=right+1;
                right=left;
            }
            max=Math.max(max,last[str.charAt(right)-'a']);
            right++;
        }
        System.out.println(str.substring(left,right+1));
        return;
    }
}
