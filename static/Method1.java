class Method1{
   String name;
   static int num;

   static void some(Method1 a){
      System.out.println(a.name+" "+num);
   }
    
   public static void main(String[] args){
       Method1 a=new Method1();
       a.name="Ashwini";
       num=19;
       some(a);
   }
}