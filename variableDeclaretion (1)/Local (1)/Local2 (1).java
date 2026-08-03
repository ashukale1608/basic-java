class Local2
{
   static void myMethod(int num1, int num2)
   {
      //System.out.println(num+num1);//get error
      System.out.println(num1+num2);
   }
   public static void main(String[] args)
   {
      int num=12;
      myMethod(22,12);
   }
}