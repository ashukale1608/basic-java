import java.util.Scanner;
public class AverageNumInArr {
    public static void main(String[] args) {
        int arr[]=new int[3];
        Scanner s=new Scanner(System.in);
        int add=0;
        for(int a=0;a<arr.length;a++){
            arr[a]=s.nextInt();
            add=arr[a]+add;
        }   
        System.out.println("average of array is : "+add*arr.length);

        



        // if(arr[0]>arr[1] && arr[0]>arr[2]){
        //     System.out.println("largest number is "+arr[0]);
        // }
        // else if(arr[1]>arr[0] && arr[1]>arr[2]){
        //     System.out.println("largest number is "+arr[1]);
        // }
        // else if(arr[2]>arr[1] && arr[2]>arr[0]){
        //     System.out.println("largest number is "+arr[2]);
        // }
    }
}
