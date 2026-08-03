import java.util.Scanner;
class Add{
   public static void main(String[] args){
      Scanner num=new Scanner(System.in);

      System.out.print("Enter number 1 : ");
      int num1=num.nextInt();
      System.out.print("Enter number 1 : ");
      int num2=num.nextInt();
      System.out.print("Enter number 1 : ");
      int num3=num.nextInt();
      
      int sum=num1 + num2 + num3;
      System.out.println("sum of three number : "+sum);
   }
}