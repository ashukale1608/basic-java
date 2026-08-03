package multiple;

public class SevingAC extends BankAc {
    int balance;
    SevingAC(String name,int ACnum){
        super(name,ACnum);
    }
    @Override
    int deposit(int balance,int depositAMT){
        return balance+depositAMT;
    }
    @Override
    int withdrow(int balance,int withdrowAMT){
        if(balance>withdrowAMT)
            return balance-withdrowAMT;
        else
            System.out.println("you can not withdrow money.");
            return balance;
    }
    @Override
    int getBalance(int balance){
        return balance;
    }

}
