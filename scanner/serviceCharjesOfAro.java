import java.util.Scanner;
public class serviceCharjesOfAro {
   public static void main(String args[]){
      Scanner s=new Scanner(System.in);
      System.out.println("Enter 10 year charjes of aro : ");
      int arr[]=new int[10];
      for(int a=0;a<arr.length;a++){
        String num=s.nextLine();
        arr[a]=Integer.parseInt(num);
      }
      int charjesOfAro=0;
      for(int a:arr){
        charjesOfAro=a+charjesOfAro;
      }
      System.out.println(charjesOfAro);
   }
    
}
