import java.util.Scanner;
public class SumOfNumInArr {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);  
        int arr[]=new int[6]; 
        int add=0;
        for(int a=0;a<arr.length;a++){
            System.out.print("Enter a num "+(a+1) +" : ");
            arr[a]=s.nextInt();
            add=arr[a]+add;
        }   
        System.out.println("Addition of array elemant are : "+add);
    }
}
