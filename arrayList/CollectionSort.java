import java.util.Collections;
import java.util.ArrayList;
import java.util.Comparator;

public class CollectionSort {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<Integer>();
        Comparable com=new Comparable<Integer>() {

            @Override
            public int compareTo(Integer o) {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'compareTo'");
            }
            
        };
        num.add(40);
        num.add(135);
        num.add(22);
        num.add(54);
        num.forEach(com);
        for(int a : num){
            System.out.println(a);
        }
        // Collections.sort(num);
        // for(int a : num){
        //     System.out.println("using collections : " + a);
        // }

    }

    
    
}