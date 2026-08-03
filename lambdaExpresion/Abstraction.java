abstract class AbstractionCalss{
    abstract void show(int n);
}
class SubClass extends AbstractionCalss{
    void show(int n){
        System.out.println("number is : "+n);
    }
}
public class Abstraction {
    public static void main(String[] args) {
        // AbstractionCalss a=(int n)->{  we can not use lambda expression with abtsract class
        //     System.out.println("hello");
        // };
        SubClass s=new SubClass();
        s.show(3);
        
    }
}
