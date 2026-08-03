import java.util.ArrayList;
public class SetMethod {
    public static void main(String args[]){
        ArrayList<Boolean> setItem =new ArrayList<Boolean>();
        setItem.add(true);
        setItem.add(false);
        setItem.add(true);
        setItem.add(false);
        setItem.add(true);

        setItem.set(0,false);

        for(Boolean b : setItem){
            System.out.println(b);
        }
    }
}
