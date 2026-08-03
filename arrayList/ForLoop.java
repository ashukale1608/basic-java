import java.util.ArrayList;
public class ForLoop {
    public static void main(String a[]){
        ArrayList<Float> floatingNum = new ArrayList<Float>();
        floatingNum.add(1.1f);
        floatingNum.add(2.2f);
        floatingNum.add(3.3f);
        floatingNum.add(4.4f);
        floatingNum.add(5.5f);

        for(int i=0;i<floatingNum.size();i++){
            System.out.println(floatingNum.get(i));
        }

    }
}
