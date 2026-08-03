public class RevarsIntegerArr {
    public static void main(String args[]){
        int []arr={0,1,2,3,4,5,6,7,8};
        for(int a:arr){
            System.out.print(a+" ");
        }
        System.out.println("After");
        for(int a=0;a<arr.length/2;a++){
            int tem=arr[a];
            arr[a]=arr[arr.length-a-1];
            arr[arr.length-a-1]=tem;
        }
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
