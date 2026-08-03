class Instance2{
  String a;
  String b;
  Instance2(String nameF,String nameL){
      a=nameF;
      b=nameL;
  }
  static void printSome(){
     System.out.println(nameF);
     System.out.println(nameL);
  }
  public static void main(String[] args){
     Instance2 number=new Instance1("Aswini" , "Kale");
     number.printSome();
     
  } 
}