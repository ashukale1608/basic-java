class A{
   float l;
   float w;
   A(float le,float we){
      l=le;
      w=we;
   }
   void show(){
      System.out.println("Area of retangal : "+l*w);
   }
   public static void main(String[] args){
     A a=new A(2.3f,3.2f);
     a.show();
   }
}