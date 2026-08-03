import java.util.Scanner;
public class Farmer 
{
    double hector(long ackar , float c)
    {
        return (ackar / c) ;
    }
    double totalInsurans(double he){
        if(he<10)
            return ((he*5/100)*5_000);
        else
           return ( (he*2.5/100)*5_000);
    }
    public static void main(String[] args) 
    {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter your land in ackar : ");
        long ackar = s.nextLong();

        final float c = 2.5f; 

        Farmer f = new Farmer();
        double he = f.hector(ackar,c);
        System.out.println("your land in hector are : " + he);

        double in = f.totalInsurans(he);
        System.out.println("gavarment give you insurans  : " + in);
    }   
}
