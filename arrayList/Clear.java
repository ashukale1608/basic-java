import java.util.ArrayList;
public class Clear {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<Integer>();
        num.add(11);
        num.add(22);
        num.add(33);
        num.add(44);
        num.add(55);

        num.clear();

        for(int n : num){
            System.out.println(n); // nothing print 
            //blanck 
        }
        
        
    }
}
