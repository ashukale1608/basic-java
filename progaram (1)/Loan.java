import java.util.Scanner;
public class Loan {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter amount : ");
        long amount = s.nextLong();
        System.out.print("Enter Year : ");
        int year = s.nextInt();
        final float intrestInparsentage = 11f;
        float intrest = (amount * intrestInparsentage)/100;

        System.out.println("Intrest for one year : " + intrest);

        float totalIntrest = intrest * year;

        System.out.println("Intrest for " + year + " years : " + totalIntrest);


    }
}
