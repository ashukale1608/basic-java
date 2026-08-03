import java.util.Scanner;
public class Age {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age=s.nextInt();
        String ans= age<18 ? "Your not eligible to vote !" : "Your eligible yo vote !";
        System.out.println(ans);
    }    
}
