enum A{
    reading,writing,lisaing,spanking;
    public String n() {
        // System.out.println();
        return "Ashu";
    }
}
public class EnumFirst {
    public static void main(String[] args) {
        // System.out.println(A.lisaing);
        // System.out.println(A.reading);
        // System.out.println(A.writing);
        // System.out.println(A.spanking);
        // A a1 = new A();
        A[] a=A.values();

        // String name=a1.n();
        // System.out.println(name);

        for(A s : a){
            // System.out.println(s + " "+s.ordinal());
            // reading 0
            // writing 1
            // lisaing 2
            // spanking 3 

            // System.out.println(s.toString());
            // reading
            // writing
            // lisaing
            // spanking

            // System.out.println(s.hashCode());//hashchode

            System.out.println(s.name());
            // reading
            // writing
            // lisaing
            // spanking

            // System.out.println(s.getClass());
            // System.out.println(s.getDeclaringClass());
            // class A
            // class A
            // class A
            // class A
            
            


        }

    }
    
}