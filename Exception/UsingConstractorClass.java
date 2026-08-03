class MyException extends Exception{

    public MyException(String string) {
        super(string);
    }
    
}
public class UsingConstractorClass {
    public static void main(String[] args) {
        int a = 9;
        int div = 8;
        try{
            div /=a;
            if(div == 0){
                div = 8/1;
                throw new MyException("I dont want div is 0 .");
            }
        }
        catch(MyException e){
            System.out.println("Your div = 0 ."+ e);
        }
        catch(Exception e){
            System.out.println("Somthing is wrong ."+e);
        }
        System.out.println("div is : " + div);
    }
}
