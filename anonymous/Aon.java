class A{
    A(){
        System.out.println("in A");
    }
    void show(){
        System.out.println("in Show");
    }
}
public class Aon {

    public static void main(String[] args) {
        new A();
        new A().show();
    }
} 

