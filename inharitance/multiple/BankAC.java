package multiple;
import java.util.Scanner;
class BankAc{
    String name;
    int ACnum;
    BankAc(String name,int ACnum){
        this.ACnum=ACnum;
        this.name=name;
    }

    int withdrow(int balance,int withdrowAMT){
        if(balance>withdrowAMT)
            return balance-withdrowAMT;
        else
            System.out.println("you can not withdrow money.");
            return 0;
    }
    int getBalance(int balance){
        return 0;
    } 
    int deposit(int balance,int depositAMT){
        return balance+depositAMT;
    }
    public static void main(String[] args) {
            int balance=0;
        Scanner s=new Scanner(System.in);
        SevingAC ac=new SevingAC("ashu",3);
        int temp=1;
        int what;
        while(temp==1){
            System.out.print("Enter what you want (1:get balance\n2:deposit balance\n3:withdrow balance\n4:exit): ");
            what=s.nextInt();
            switch(what){
                case 1:
                   System.out.println("your balance is : " + ac.getBalance(balance));
                break;
                case 2:
                     System.out.print("enter how much AMt to deposit : ");
                    int depositAMT=s.nextInt();
                    balance=ac.deposit(balance, depositAMT);
                    System.out.println("you balance is : " + balance );
                break;
                case 3:
                    System.out.print("Enter how much AMT to withdrow : ");
                    int withdrow=s.nextInt();
                    balance=ac.withdrow(balance, withdrow);
                    System.out.println("Your balance is : "+ balance);
                break;
                case 4:
                   temp=0;
                break;
                default:
                   System.out.println("Somthing is worng.");
            }
        }        
    }
}