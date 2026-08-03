/**
 * First
 */
public class First {

    public static void main(String[] args) {
        A obj=new B();
        obj.show();
    }
}
class A{
    public void show(){
        System.out.println("in A class");
    }
}
class B extends A{
    public void show(){
        System.out.println("in B class");
    }
}