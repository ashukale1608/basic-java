

public class Super{
  public static void main(String[] args){
    B a=new B();
  }
}
class A{
  A(){
    
    System.out.println("in A");
  }
  A(int n){
    System.out.println("in A int");
  }
}

class B extends A{
  B(){
    super(2);
    System.out.println("in B");
  }
  B(int n){
    	
    
    System.out.println("in B int");
  }
}