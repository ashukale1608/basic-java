/**
 * Impliments
 */
public class Impliments {

    public static void main(String[] args) {
        A obj=new A(){
            public void some(){
                System.out.println("in new some method");
            }
            public void show(){
                System.out.println("in new show method");
            }
           int num=12;
        };
        //A obj= new B();
        obj.some();
        obj.show();
        // A.name="ashwini";//  get error becouse final variable
        System.out.println(A.num);//output 5763
        System.out.println(A.name);// output Ashu
        
    }
}

interface A{
    // void some(){
        // it give error
    // }
    void some();// allread creat public abstract is diffend

    void show();
    int num=5763;
    String name="Ashu";
    // String name;  it give a error becouse it is static & final variable
}
// class B implements A{
//     public void some(){
//         System.out.println("in some method");
//     }
//     public void show(){
//         System.out.println("in show method");
//     }
// }