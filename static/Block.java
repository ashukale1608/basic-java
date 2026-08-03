class Block{
   //int a;
   Block(){   //(int a){
      //this.a=a;
      System.out.println("in constractor");
   }
   static{
      System.out.println("in static block");
   }
   public static void main(String[] args){
      Block a1=new Block();
      Block a2=new Block();
      Block a3=new Block();
     // Block a=new Block(2);same

      
   }
}
//in static block
//in constractor
//in constractor
//in constractor