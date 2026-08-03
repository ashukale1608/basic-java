class Add{
   int num1=42;
   int num2=564;
   public void add(){
      System.out.println("Add two number " + (num1+num2));
   }
   public static void main(String a[]){
      Add a1=new Add();
      a1.add();
   }
}