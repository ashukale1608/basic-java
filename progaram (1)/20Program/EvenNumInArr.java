import java.util.Scanner;

public class EvenNumInArr {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int arr[]=new int[5];
        for(int a=0;a<5;a++){
            arr[a]=s.nextInt();
            
        }
        for(int a=0;a<arr.length;a++){
            if(arr[a]%2==0){
                System.out.println("num is : "+ arr[a]);
            }
        }


    }
}
