public class This {
    public static void main(String[] args) {
        B a=new B();
    }    
}

class A{
    public A(){
        this(6);
        System.out.println("in A");
    }
    public A(int n){
        System.out.println("in A int");
    }
}
class B extends A{
    public B(){
        this(4);
        System.out.println("in B");      
    }    
    public B(int n){
        System.out.println("in B int ");
    }
}
