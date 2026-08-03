import java.util.Arrays;
public class IntArray{
    public static void main(String args[]){
        int[] arr=new int[5];
        arr[0]=23;
        arr[1]=12;
        arr[2]=98;
        arr[3]=65;
        arr[4]=45;
        System.out.println("after");

        
        for(int num:arr)
           System.out.println(num);


        System.out.println("befor");
        
        Arrays.sort(arr);
        for(int num:arr)
           System.out.println(num);
    }
}