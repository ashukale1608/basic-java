
public class ArrayIndexOutOf {
    public static void main(String[] args) {
        int arr[]={0,1,2,3,4};

        System.out.println(arr[4]); // 4
        try{
            System.out.println(arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("This addres of value is not decaler. defolat value is 1 ");
        }
        catch(Exception e){
            System.out.println("somthing is ");
        }
    }
}
