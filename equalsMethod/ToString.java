
public class ToString {
    public static void main(String[] args) {
        A a = new B();
        a.name = "Ashu";
        a.num = 19;

        B obj=(B)a;
        obj.name="Ashu";
        obj.num=19;

        A a1 = new B();
        a1.name = "Ashu";
        a1.num = 19;

        System.out.println(a);
        System.out.println(a.equals(a1));
    }

    
    
}
class B extends A{
    public String toString() {
        return "ToString []";
    }

}

class A {
    String name;
    int num;

    public String toString() {
        return "Hey";
    }
    

    public boolean equals(A that) {
        return this.name.equals(that.name) && this.num == that.num;
    }
    // @Override
    // public int hashCode() {
    // final int prime = 31;
    // int result = 1;
    // result = prime * result + ((name == null) ? 0 : name.hashCode());
    // result = prime * result + num;
    // return result;
    // }
    // @Override
    // public boolean equals(Object obj) {
    // if (this == obj)
    // return true;
    // if (obj == null)
    // return false;
    // if (getClass() != obj.getClass())
    // return false;
    // A other = (A) obj;
    // if (name == null) {
    // if (other.name != null)
    // return false;
    // } else if (!name.equals(other.name))
    // return false;
    // if (num != other.num)
    // return false;
    // return true;
    // }
}