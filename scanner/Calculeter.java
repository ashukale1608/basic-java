import java.util.Scanner;

public class Calculeter {
	public static void main(String args[]) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter first number : ");
		int num1 = Integer.parseInt(s.nextLine());
		System.out.print("Enter second number : ");
		int num2 = Integer.parseInt(s.nextLine());
		System.out.print("Enter opretion : ");
		String op = s.nextLine();
		if (op.equals("add")) {
			int add = num1 + num2;
			System.out.println("Addition is : " + add);
		} else if (op.equals("sub")) {
			int sub = num1 - num2;
			System.out.println("subastraction is : " + sub);
		} else if (op.equals("mul")) {
			int mul = num1 * num2;
			System.out.println("maltipecetion is : " + mul);
		} else if (op.equals("div")) {
			int div = num1 / num2;
			System.out.println("division is : " + div);
		} else {
			System.out.println("you enter wroang opretion.");
		}
	}
}