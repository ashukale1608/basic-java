import java.util.Scanner;
class charDigit{
  public static void main(String[] args){
    Scanner b=new Scanner(System.in);
    System.out.print("Enter any char : ");
    char a=b.next().charAt(0); 
    if(a>='0' && a<='9'){
      System.out.println("char is digit");
    }
    else{
      System.out.println("char is not digit");
    }
 
  }
}