public class MoreInterface {
    public static void main(String[] args) {
        X obj = new X() {
            public void a() {
                System.out.println("in new A class a method ");
            }

            public void b() {
                System.out.println("in new B class b method ");
            }

            public void c() {
                System.out.println("in new C class c method ");
            }

            public void d() {
                System.out.println("in new D class d method ");
            }

        };
        obj.a();
        obj.b();
        obj.c();
        obj.d();
    }
}

interface A {
    // void a(){
    // get error
    // }
    void a();
}

interface B {
    void b();

}

interface C {
    void c();

}

interface D {
    void d();

}

class X implements A, B, C, D {
    public void a() {
        System.out.println("in A class a method ");
    }

    public void b() {
        System.out.println("in B class b method ");
    }

    public void c() {
        System.out.println("in C class c method ");
    }

    public void d() {
        System.out.println("in D class d method ");
    }

}
// output is :
// in new A class a method 
// in new B class b method 
// in new C class c method 
// in new D class d method 
