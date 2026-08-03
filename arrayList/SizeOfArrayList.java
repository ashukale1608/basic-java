import java.util.ArrayList;

public class SizeOfArrayList {

    public static void main(String a[]){
        ArrayList<Long> numInLong = new ArrayList<Long>();
        numInLong.add(1111111l);
        numInLong.add(2222222l);
        numInLong.add(333333l);

        System.out.println("Size of numInLong : " + numInLong.size()); //3

    }
}
