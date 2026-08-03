import java.util.Scanner;
class First
{
   static void MyMethod(){
      Scanner a=new Scanner(System.in);
      System.out.print("Enter your name : ");
      String name=a.nextLine();
      System.out.print("Enter your age : ");
      int age=a.nextInt();
      System.out.println("Your name is " +name);
      System.out.println("Age is " +age);
   }
   public static void main(String[] args)
   {
     MyMethod();
     MyMethod();
     MyMethod();
     MyMethod();
     MyMethod();
     System.out.println(name);// get a error
   }
}