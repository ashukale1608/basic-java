
public class First {
    public static void main(String[] args) {
        A a1=new A(){
            public int add(int n1,int n2){
                return n1+n2;
            }
            public void show(){
                System.out.println("in show");
            }
        };
        
        // A a1 = () -> {
        //     System.out.println("in show");
        //     // return n1+n2;
        // // };
        // };
       System.out.println( a1.add(2,3));
       a1.show();
    }
}
interface A {
    int add(int n1 , int n2);
    void show();
}


// new A() {
//             public void show()