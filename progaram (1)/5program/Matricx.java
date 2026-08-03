/**
 * Matricx
 */
public class Matricx {

    public static void main(String[] args) {
        int arr[][]={{1,4},{5,2}};
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length;j++){
                System.out.println(arr[i][j]+arr[i+1][j]);
            }
        }
        int arr1[][]={{4,2},{5,9}};
        for(int i=0;i<arr1.length-1;i++){
            for(int j=0;j<arr1.length;j++){
                System.out.println(arr1[i][j]+arr1[i+1][j]);
            }
        }
    }
}