class Main{
   String name;
   int num;
   
   Main(String n ,int nu){
      name=n;
      num=nu;
   }
   void printSome(){
      System.out.println("Hii "+name);
      System.out.println(num);
   }
}
public class Exm1{
  public static void main(String[] args){
       Main a=new Main("Ashu",19);
       a.printSome();
  }
}