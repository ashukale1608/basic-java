class Star1{
   public static void main(String[] args){
      for(int a=0 ; a<=3 ; a++){
         for(int p=4 ; p>=a ; p--){
            System.out.print(" ");
         }
         for(int m=1;m<=a;m++){
            System.out.print("*");
         }
         System.out.println();
      }
      for(int a=1 ; a<=4 ; a++){
         for(int p=1 ; p<=a ; p++){
            System.out.print(" ");
         }
         for(int m=4;m>=a;m--){
            System.out.print("*");
         }
         System.out.println();
      }     
   }
}