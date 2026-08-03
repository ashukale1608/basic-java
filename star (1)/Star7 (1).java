class Star7{
   public static void main(String[] args){
      for(int a=1 ; a<=4 ; a++){
         for(int m=4;m>=a;m--){
            System.out.print(" ");
         }
         for(int p=1 ; p<=a ; p++){
            System.out.print("*");
         }
         for(int m=2;m<=a;m++){
            System.out.print("+");
         }

         System.out.println();
      }
   }
}