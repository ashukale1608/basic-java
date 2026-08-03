import java.util.Scanner;
public class PrimeNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=s.nextInt();
        int c=0;
        for(int a=0;a<=num;a++){
            int ans=num%a==0 ? c++ : c ;
        }
    }
}
