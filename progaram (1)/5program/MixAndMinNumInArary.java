import java.util.Scanner;
class MixAndMinNumInArary{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int[] arr= new int[10];
        for(int i=0; i<arr.length;i++){
            System.out.printf("Enter a num of element index of %d : ",i);
            arr[i]=s.nextInt();
        }
        int max=0;
        int tem=0;
        for(int i=0;i<arr.length-1;i++){
            max= Math.max(arr[i],arr[i+1]);
            if(max==arr[i]){
                tem=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=tem;
            }

        }
        System.out.println("Max number is "+max);
        int min=0;
        for(int i=0;i<arr.length-1;i++){
            min= Math.min(arr[i],arr[i+1]);
            if(min==arr[i]){
                tem=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=tem;
            }

        }
        System.out.println("Min number is "+min);
    }

}