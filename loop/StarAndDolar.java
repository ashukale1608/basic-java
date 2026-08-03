public class StarAndDolar{
   public static void main(String args[]){
      for(int a=0;a<=5;a++){
         for(int b=0; b<a;b++){
            if(a%2==0){
               System.out.print("$");
            }else{
               System.out.print("*");
            }
         }
         System.out.println();
      }
   }
}