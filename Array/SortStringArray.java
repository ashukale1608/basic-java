import java.util.Arrays;
public class SortStringArray {
    public static void main(String[] args) {
        String names[]=new String[5];
        names[0]="Ashu";
        names[1]="Vaishu";
        names[2]="Vedu";
        names[3]="Abhi";
        names[4]="Bhushan";

        System.out.println("after");
        for(String n:names)
           System.out.println(n);

        Arrays.sort(names);

        System.out.println("befor");
        for(String n:names)
           System.out.println(n);
    }
}
