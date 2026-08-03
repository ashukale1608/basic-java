import java.util.Scanner;
class Fibonacci{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter any number : ");
        int count=s.nextInt();
        int n1=0,n2=1,n3;
        for(int a=0;a<=count;a++){
            n3=n1+n2;
            n1=n2;
            n2=n3;
            System.out.println(n3);

        }//1 2 3 5 8
    }
}