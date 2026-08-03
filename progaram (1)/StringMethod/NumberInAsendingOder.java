import java.util.Arrays;

public class NumberInAsendingOder{

	public static void main(String args[]){
		String[] ar=args;
		// for(int a=0;a<ar.length;a++){
			int arr[]=Arrays.stream(ar);


		// int arr[]={12,34,23,76,56};
		for(int a=0;a<arr.length;a++){
			for(int b=a+1;b<arr.length;b++){
				if(arr[a]>arr[b]){
			        int tem=arr[b];
			        arr[b]=arr[a];
			        arr[a]=tem;
		        }
			}			
		}
		for(int print:arr){
			System.out.println(print);
		}
		
	}
}