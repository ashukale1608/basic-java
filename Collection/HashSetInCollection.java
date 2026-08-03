import java.util.Set;
import java.util.HashSet;

public class HashSetInCollection {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        set.add(12);
        set.add(34);
        set.add(11);
        set.add(88);
        set.add(43);
        set.add(34);
        set.add(11);

        System.out.println(set);// it not get repeted value


        // System.out.println(set.get(5));  in the set there is not "get" method.
    }
}
