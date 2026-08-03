import java.util.Scanner;

public class NewLineUseModul {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        for(int i=0;i<3;i++){
            String str=s.next();
            int num=s.nextInt();
            System.out.printf("%-15s%03d%n",str,num);
        }   
        System.out.println();     
    }
}