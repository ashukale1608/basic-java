/**
 * First
 */
// public class First {

//     public static void main(String[] args){
//         A a=new A();
//         a.show();
//         A.B b=a.new B();
//         b.show();
//     }
// }


//  class A {
//     public void show(){
//         System.out.println("in A Show method");
//     }
    
//     class B {
//         public void show(){
//             System.out.println("in B show method");
//         }
    
        
//     }    
// }


// if class is static

public class First {

    public static void main(String[] args){
        A a=new A();
        a.show();
        // A.B b=a.new B();give you error
        A.B b=new A.B();
        b.show();
    }
}


 class A {
    public void show(){
        System.out.println("in A Show method");
    }
    
    static class B { // we can use static key word only inner class
        public void show(){
            System.out.println("in B show method");
        }
    
        
    }    
}

