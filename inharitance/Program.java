// public class Program {
//     public static void main(String[] args) {
//         // Laptop l=new Laptop();
//         Developer d=new Developer();
//         Computer b=new Desktop();
//         Computer l=new Laptop();
//         // Computer c=new Computer();

//         d.dev(b);
        // d.dev(l);
        
//     }
// }
// abstract class Computer{
//     public abstract void com();
// }
// class Desktop extends Computer{
//     public void com(){
//         System.out.println("Computer");
//     }
// }
// class Laptop  extends Computer{
//     public void com(){
//         System.out.println("laptop");
//     }
// }
// class Developer{
//     public void dev(Computer lap){
//         lap.com();
//     }
// }
public class Program {
    public static void main(String[] args) {
        // Laptop l=new Laptop();
        Developer d=new Developer();
        Computer b=new Desktop();
        Computer l=new Laptop();
        // Computer c=new Computer();

        d.dev(b);

        d.dev(l);
        
    }
}
interface  Computer{
    public abstract void com();
}
class Desktop implements Computer{
    public void com(){
        System.out.println("Computer");
    }
}
class Laptop  implements Computer{
    public void com(){
        System.out.println("laptop");
    }
}
class Developer{
    public void dev(Computer lap){
        lap.com();
    }
}
