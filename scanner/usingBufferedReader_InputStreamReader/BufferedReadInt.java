package using;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReadInt {
    public static void main(String[] args) throws IOException{
        InputStreamReader in=new InputStreamReader(System.in);
        BufferedReader b=new BufferedReader(in);
        System.out.print("Enter your name : ");
        String name=b.readLine();
        System.out.println(name);

        System.out.print("Enter your age : ");
        int age=Integer.parseInt(b.readLine());
        System.out.println(age);

        System.out.print("Enter your HSC marks : ");
        float mark=Float.parseFloat(b.readLine());
        System.out.println(mark);

        System.out.print("Enter your division : ");
        char div=b.readLine().charAt(0);
        System.out.println(div);
    }
}
