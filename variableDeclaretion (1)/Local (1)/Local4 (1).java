class Local4
{
   static String n;
   Local4(String name){
       n=name;
   }
   static void printSome(){
      System.out.println("your name is "+ n);
      //System.out.println("your name is "+ name);// get error name is a local vaiable
   }
   public static void main(String[] args)
   {
     Local4 a=new Local4("Ashwini");   
     a.printSome();  
   }
}