class PrimeNum{
   public static void main(String args[]){
      int num=23,c=0;
      for(int i=1;i<num;i++)
      {
         if(num%2==0){
           c++;
         }
      }
      
      if(c==2){
         System.out.println(num + " is prime number .");
      } 
      else{
         System.out.println(num + " is not prime number");
      } 
    
   }
}