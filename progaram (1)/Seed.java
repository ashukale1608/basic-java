import java.util.Scanner;
 public class Seed{
    float acer;
    float totalHector;
    static float price = 12.53F;
    float seed;
    
    float hector(){
        return (acer / 2.5f);
    }
    float totalSeed(){
        return acer * 23*2;
    }
    float totalPrice(){
        return seed * price;                              
    }

    

    public static void main(String[] args) {
        Farmer farmer = new Farmer();
        farmer.ashu();        
        
    }

}
/**
 * Farmer
 * 
 */
class Farmer{
    void ashu(){
        Scanner s = new Scanner(System.in);

        Seed ashu = new Seed();
        System.out.print("Enter your land in acer : ");
        ashu.acer = s.nextFloat();
        ashu.totalHector = ashu.hector();
        System.out.println("Total hector : " + ashu.totalHector);
        ashu.seed = ashu.totalSeed();
        System.out.println("Total seed : " + ashu.seed + " gm");
        System.out.println("total seed price : " + ashu.totalPrice() );

    }    
}