public class Add{
   public static void main(String args[]){
      int add=0;
	  
      for(int a=1;a<=100;a++){
		  if(a%2==0){
			  
             add +=a;
		  }
      }
      System.out.println("Addition of all even number between 1 to 100 : " + add);
   }
}