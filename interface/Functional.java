@FunctionalInterface
interface A{
    void show();
    // void run(); it get error becuse 
    // we use @FunctionalInterface it means we can create only one methos 

}

public class Functional {
    public static void main(String[] args) {
        A a = new A(){
            @Override
            public void show() {
                System.out.println("in show");
            }
        };
        a.show();
    }

    
}
