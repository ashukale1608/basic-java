import java.lang.annotation.Inherited;

/**
 * Overrid
 */
public class Overrid {   
}



class A {
    // @Override it get error
    void show(){
        System.out.println("in A show !");
    }    
}
    

class B  extends A{
    @Override
    void show(){
        System.out.println("in B show !");
    }    
}