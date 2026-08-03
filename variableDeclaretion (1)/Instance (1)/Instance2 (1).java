class Instance2{
  int a;
  int b;
  Instance2(int num1,int num2){
      a=num1;
      b=num2;
  }
  static void printSome(){
     System.out.println(a);
     System.out.println(b);
  }
  public static void main(String[] args){
     Instance2 number=new Instance2(12,24);
     number.printSome();
     
  } 
}