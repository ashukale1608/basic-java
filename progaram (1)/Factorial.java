import java.util.Scanner;
public class Factorial {
    void factNum1(int num1){
        int fact=1;
        for(int a=1;a<=num1;a++){
            fact *=a;
        }
        System.out.println(fact);
    }
    void factNum2(int num2){
        int fact=1;
        for(int a=1;a<=num2;a++){
            fact *=a;
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Factorial obj = new Factorial(); 

        System.out.print("Enter numbre1 : ");
        int num1 = s.nextInt();
        obj.factNum1(num1);

        System.out.print("Enter number2 : ");
        int num2 = s.nextInt();
        obj.factNum2(num2);


    }
    
}
