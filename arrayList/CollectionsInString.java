import java.util.ArrayList;
import java.util.Collections;

public class CollectionsInString {
    public static void main(String[] a){
        ArrayList<String> name = new ArrayList<String>();
        name.add("Ashu");
        name.add("vaishu");
        name.add("Vedanti");
        name.add("Bhushan");
        name.add("Abhi");
        name.add("Rohan");

        for(String allName : name){
            System.out.println(allName);
        }

        Collections.sort(name);

        for(String allName : name){
            System.out.println("using Collection with String : " + allName);
        }
    }
    
}
