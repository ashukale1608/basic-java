/**
 * first
 */
public class first {

    public static void main(String[] args) {
        // B a=new B();
        // a.some();
        // A b=new B();
        A a=new B()
        {
            public void some(){
                System.out.println("in object");
            }
        };
        a.some();
        a.show();
    }
}
 abstract class A{
    abstract public void some();
    void show(){
        System.out.println("hiiiiii");
    }
}
/**
 * B exstent
//  */
  class B extends A {

   
    
    public void some() {
       System.out.println("in abstract ");
        
    }    
}