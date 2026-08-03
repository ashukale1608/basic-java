
public class EnumIfElse {
    public static void main(String[] args) {
        
        A a=A.Friday;
        if(a==A.Monday){
            System.out.println("Today is Monday !");
        }
        else if(a==A.Tuesday){
            System.out.println("Today is Tuesday !");
        }
        else if(a==A.Wednesday){
            System.out.println("Today is Wednesday !");
        }
        else if(a==A.Thuesday){
            System.out.println("Today is Thuesday !");
        }
        else if(a==A.Friday){
            System.out.println("Today is Friday !");
        }
        else if(a==A.Saturday){
            System.out.println("Today is Saturday !");
        }
        else{
            System.out.println("Today is Sunday");
        }
    }
    
}
enum A{
    Monday,Tuesday,Wednesday,Thuesday,Friday,Saturday,Sunday;
}
