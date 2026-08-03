class Star1{
   public static void main(String[] args){
      for(int a=1 ; a<=4 ; a++){
         for(int m=1 ; m<=a ; m++){
            System.out.print(" ");            
         }
         for(int p=4 ; p>=a ; p--){
            System.out.print("*");
         }
         System.out.println();
      }
   }
}