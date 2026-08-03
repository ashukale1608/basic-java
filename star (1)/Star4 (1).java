class Star4{
   public static void main(String[] args){
      for(int a=1 ; a<=4 ; a++){
         for(int p=4 ; p>=a ; p--){
            System.out.print(" ");
         }
         for(int s=1 ; s<=a ; s++){
            System.out.print("*");            
         }
         System.out.println();
      }
   }
}