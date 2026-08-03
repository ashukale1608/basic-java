package using;
import java.io.IOException;
public class UsingSystemInRead {
    public static void main(String[] args) {
        System.out.print("Enter any number : ");
    
        try {
            int num = System.in.read();
            System.out.println(num-48);

        } catch (IOException e) {
            e.printStackTrace();
        } 
    }
}
