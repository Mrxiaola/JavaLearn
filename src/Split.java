import java.util.Scanner;

public class Split {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        in.close();

        String new_str = str.substring(2,str.length()-2);

        String[] ss = new_str.split(",");
        for(String s:ss){
            System.out.println(s);
        }
    }
}
