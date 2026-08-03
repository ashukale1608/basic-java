
//give error

class Block1{
   Block1(){ 
      System.out.println("in constractor");
   }
   static{
      System.out.println("in static block");
   }
   public static void main(String[] args){ throws ClassNotFoundException
       Class.forName("Block1");
      //Block a1=new Block1();
      //Block a2=new Block1();
      //Block a3=new Block1();
   }
}
//in static block
//in constractor
//in constractor
//in constractor