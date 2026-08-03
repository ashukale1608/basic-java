// import Package.*;all file in Packeage 
//import Package.Super;only acces Super file
// p Package;
/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        // Super a=new Super();
        Sub a= new Sub();
        
        System.out.println(a.add(2, 3));
        System.out.println(a.sub(3,1));
        System.out.println(a.div(3,4));
        System.out.println(a.mul(2,4));
    }
}