import java.util.Scanner;
class Fact{
  static int fact1(int n){
    if(n==0){
      return 1;
    }
    else{
      return (n*fact1(n-1));
    }
    
  }
  public static void main(String[] rags){
    Scanner a=new Scanner(System.in);
    System.out.print("Enter any number : ");
    int num=a.nextInt();
  

    int fact=1;
    for(int b=1;b<=num;b++){
       fact *=b;
    }
    System.out.println("for : "+fact);

    System.out.println("recursion : "+fact1(num));
  }
}