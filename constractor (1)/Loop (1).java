class Just{
   String name;
   int cowNo;
   long Mnum;
   String Addeares;
   int RollNo;
   char div;
   
   Just(int RollNo,String name,long Mnum,int cowNo,String Addeares){
      this.RollNo=RollNo;
      this.name=name;
      this.Mnum=Mnum;
      this.cowNo=cowNo;
      this.Addeares=Addeares;
   }
//   void printFarmars(){
//      System.out.println("Farmar "+RollNo+"\n Name is "+name+". \n Mobael No = "+Mnum+". \n //Number of cow = "+cowNo+". \n Addeares = "+Addeares);
//   }
}

public class Loop{
   public static void main(String[] args){
      Just a=new Just(1,"Ashwini kale",1234567890l,5,"Kakadavadi");
      Just a1=new Just(2,"PK",9511619899l,2,"chas");
      Just a2=new Just(3,"Sonu",8605409899l,10,"nannaj");
      Just a3=new Just(4,"ashu",1230987645l,12,"uy78rftsyu");
    
      Just[] all=new Just[4];
      all[0]=a;
      all[1]=a1;
      all[2]=a2;
      all[3]=a3;
      for(int i=0;i<all.length;i++){
         System.out.println("Farmar "+all[i].RollNo+"\n Name is "+all[i].name+". \n Mobael No = "+all[i].Mnum+". \n Number of cow = "+all[i].cowNo+". \n Addeares = "+all[i].Addeares);
      }
      //a.printFarmars();
      //a1.printFarmars();
   }
}