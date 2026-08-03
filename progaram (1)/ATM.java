import java.util.Scanner;

public class ATM {
    static int balance=30_000;
    static final int remeberAmt=500;
    int deposit(int depositAmt){
        return depositAmt+balance;
    }
    int withdrow(int withdrowAmt){
        if((balance-500)>=withdrowAmt)
            return balance-withdrowAmt;
        else
            System.out.println("Not posible ! ");
        return 0;
        
    }
    public static void main(String[] args) {
        ATM atm=new ATM();
        
        Scanner s=new Scanner(System.in);
        System.out.println(s);
        System.out.println("What you want ?(deposit==1 or withdrow==2)");
        int want=s.nextInt();
        System.out.print("How much Amount : ");
        int amount=s.nextInt();

        if(want==1){
            System.out.println(atm.deposit(amount));
        }
        else if(want==2){
            System.out.println(atm.withdrow(amount));
        }
        
        
    }
}
