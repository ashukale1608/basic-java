
public class Throw{
    public static void main(String[] args){
        int a = 10;
        int ans =0;
        try{
            ans = 8/a;
            if(ans==0){
                throw new ArithmeticException("You have ans = 0 ! ");
            }
            
            
        }
        catch(ArithmeticException e){
            ans=8*1;
            System.out.println( "I dont want zero ! "+e);
            
        }
        catch(Exception ex){
            System.out.println("somthing is rong");
        }
        System.out.println("j : " + ans);
        System.out.println("bye");

    }
}