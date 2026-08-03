public class Shape {
    public static void main(String args[]){
        SomeShape square=new SomeShape(16);
        SomeShape retangla=new SomeShape(4,4);
        SomeShape cube=new SomeShape(3,3,3);

    }    
}
class SomeShape{
    int side;
    int areaOfSquare(){
        return side*side;
    }
   SomeShape(int side){
      this.side=side;
      int areaOfSquare=areaOfSquare();
      System.out.println("Area of Square is : "+ areaOfSquare);
   }
   int length;
   int width;
   int areaOfRetalngla(){
       return length*width;
   }
   SomeShape(int l,int w){
    length=l;
    width=w;
    int areaOfRetalngla=areaOfRetalngla();
    System.out.println("Area of retangla is : "+areaOfRetalngla);
   }
   SomeShape(int length,int width,int bace){
    int areaOfCube=length*width*bace;
    System.out.println("Area of cube is : "+ areaOfCube);
   }
}
