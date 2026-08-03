import java.util.Scanner;

class EvenOdd{
    public static void main(String args[]){
        Scanner s= new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=s.nextInt();
        String ans = num%2==0 ? "Number is even": "number is odd" ;
        System.out.println("Ans is :"+ans);
        s.close();
    }    
}