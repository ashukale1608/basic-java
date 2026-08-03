import java.util.LinkedList;
import java.util.Collections;
import java.util.Comparator;
public class SortStringUseLength {
    public static void main(String[] args) {
        LinkedList<String> name=new LinkedList<>();
        Comparator<String> com=new Comparator<String>() {
            public String compare(String a,String b){
                if()

            }
        };
        name.add("ashu");
        name.add("vaishu");
        name.add("vedu");        
        name.add("abhi");        
        name.add("bhushan");
        name.lenght();

        Collections.sort(name);
        for(String names:name){
            System.out.println(names);
        }
    }
    
}
