class Studant1{
   String name;
   int RollNum;
   float markOf10;
   float markOf12;
   long phoneNo;
     
   Studant1(String n,int RN,float m10,float m12,long No){
         name = n;
         RollNum = RN;
         markOf10 = m10;
         markOf12 = m12;
         phoneNo = No;
   }
   Studant1( int RollNum ,long phoneNo){
//        this.name=name;
        this.RollNum=RollNum;
        this.phoneNo=phoneNo;
   }
//   void printSome(){
//      System.out.println("Parents");
//      System.out.println("Name : "+name);
//      System.out.println("Roll number : "+RollNum);
//      System.out.println("Phone number : "+phoneNo);
//   }
    
   void printsome(){
       System.out.println(" ");
       System.out.println("Name : "+name);
       System.out.println("Roll No : "+RollNum);
       System.out.println("10 Mark : "+markOf10);
       System.out.println("12 Mark : "+markOf12);
       System.out.println("Phone number : "+phoneNo);
   }
}
   