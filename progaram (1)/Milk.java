import java.util.Scanner;

public class Milk{
    public float milk(float totalMilk , float rate){
       return (totalMilk*rate);
    }

    public static void main(String a[]){
        Scanner s=new Scanner(System.in);

        System.out.print("Enter your name : ");
        String name =s.nextLine();

        System.out.print("Enter your dailyMilk : ");
        float dailyMilk=s.nextFloat();

        float totalMilk = dailyMilk*30;
        System.out.println(" Total milk are : " + totalMilk);

        System.out.print("Enter a rate of milk  : ");
        float rate =s.nextFloat();

        Milk m = new Milk();
   
        float totalIncome = m.milk(totalMilk , rate);
        System.out.println("Total income are :  "+totalIncome);

        
          
    }
}