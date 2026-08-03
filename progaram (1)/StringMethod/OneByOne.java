import java.util.Scanner;

public class OneByOne {
    public static void main(String args[]){
	    Scanner s=new Scanner(System.in);
	    System.out.print("Enter a String : ");
	    String str=s.nextLine();

	    for(int a=0;a<str.length();a=a+2){
		    System.out.print(str.charAt(a));
	    }
    }
}
