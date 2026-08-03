import java.util.*;
public class CommandLineString {
    public static void main(String[] args) {
        String a = args[0];
        // String name = a;
        System.out.println("name : " + a);
        String revarse = "";

        for(int i = 0; i<a.length();i++){
            revarse = a.charAt(i) + revarse;
        }

        System.out.println(revarse);


        
        
    }
}
