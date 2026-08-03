class Pen{
   Pen(String n,String com,int pri){
      name=n;
      company=com;
      price=pri;
   }
   void show(){
     System.out.println(" Pen name : "+name+"\n company : "+company+"\n price : "+price);
   }
   public static void main(String[] args){
      Pen pen=new Pen("Boll Pen","MAX",5);
      pen.show();
   }
   
   String name;
   String company;
   int price;
}