import java.util.Scanner;
class MyException extends Exception{
    MyException( String string){
        super(string);
    }
}
public class AccountException {
        final static int maxAmt=500;
        static void account(String name[],int accountNo[],int balance[]){
            for(int a=0;a<name.length;a++){
                try{
                    if(balance[a]>=maxAmt){
                        System.out.printf("name : %s . accountNo : %d . balance : %d .\n",name[a],accountNo[a],balance[a]);
                    }else{
                        throw new MyException(name[a]+"Your balance is less.");
                    }
                }catch(MyException my){
                    System.out.println(my);
                }
            } 
        }
        
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String[] name={};
        int accountNo[]={};
        int balance[]={};
        for(int a=0;a< name.length;a++){
            System.out.print("Enter your name : ");
            name[a]=s.nextLine();
            System.out.print("Enter your Account number : ");
            accountNo[a]=s.nextInt();
            System.out.print("Enter your balance : ");
            balance[a]=s.nextInt();
        }
        account(name, accountNo, balance);    
    }
}
