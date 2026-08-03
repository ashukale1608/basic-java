import java.util.Scanner;

class ScanIntAndString{
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=s.nextInt();
        s.nextLine();
        System.out.print("Enter your name : ");
        String name=s.nextLine();
        System.out.println(num);
        System.out.println(name);
    }

}