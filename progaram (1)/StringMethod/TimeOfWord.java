class TimeOfWord{
   String par;
   int timeOfWord(){
      int count=0;
      for(int i=0;i<par.length();i++){
         //char c=par.charAt(i);
		 if(par.charAt(i) == 'j'){
		    if(par.charAt(i+1)=='a'){
				if(par.charAt(i+2)=='v'){
					if(par.charAt(i+3)=='a'){
					    count++;	
					}
				}
			   
			}
		 }
	  }
	  return count;
           
   }
   public static void main(String args[]){
      TimeOfWord t=new TimeOfWord();
	  t.par="I am Indian.i like java. And i am BCA studend too. Now i am working on java. java is so popular language in the word. Now java has most dimand in the carant job marcet. java has so many fuature.";
	  int totalWord = t.timeOfWord();
	  System.out.println("In this paragraph \"java\" word is "+totalWord+" times.");
   
   }

}