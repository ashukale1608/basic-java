import java.util.Scanner;
class Number{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int arr[]=new int[5];
        for(int a=0;a<5;a++){
            arr[a]=s.nextInt();
            System.out.println("num "+ a +" is : "+ arr[a]);
        }


    }
}