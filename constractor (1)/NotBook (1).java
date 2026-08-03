class NotBook{
   public static void main(String[] args){
     NotBook book=new NotBook("Not Book","Krishna",35);
     book.show();
   }
   String name;
   String company;
   int price;
   void show(){
     System.out.ptintln(" name : "+name+"\n company : "+company+"\n price : "+price);
   }
   NotBook(String n,String co,int p){
       name=n;
       company=com;
       price=p;
   }
}