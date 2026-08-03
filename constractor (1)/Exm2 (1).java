class Exm2{
   public static void main(String[] args){
     Exm2 book=new Exm2("Not Book","Krishna",35);
     book.show();
   }
   String name;
   String company;
   int price;
   void show(){
     System.out.ptintln(" name : "+name+"\n company : "+company+"\n price : "+price);
   }
   Exm2(String n,String co,int p){
       name=n;
       company=com;
       price=p;
   }
}