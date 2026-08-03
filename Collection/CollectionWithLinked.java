import java.util.Collection;
import java.util.LinkedList;
public class CollectionWithLinked{
    public static void main(String args[]){
        LinkedList<String> names=new LinkedList<>();
        names.add("ashu");
        names.add("vaishu");
        names.add("vedu");
        names.add("abhi");
        names.add("bhushan");
        Collection<String> friend=new LinkedList<>();

        System.out.println("names.get() : " + names.get(3));
        System.out.println("names.getFirst() : "+ names.getFirst());
        System.out.println("names.getLast() : "+ names.getLast());
        System.out.println("names : " +names);
        System.out.println("names.hashCode() : " + names.hashCode());
        // System.out.println(names.get()); is not work in collection       
        System.out.println("names.size() : " + names.size());        
        System.out.println("names.contains(\"ashu\") : " + names.contains("ashu"));        
        System.out.println("names.remove(\"bhushan\")" + names.remove("bhushan"));        
        System.out.println("names.retainAll(names)" + names.retainAll(names));
        friend.addAll(names);
        System.out.println("friend : " + friend);

        System.out.println("names.removeFirst() : "+ names.removeFirst());
        System.out.println("names.removeLast() : "+ names.removeLast());

        System.out.println("names : " + names);
        System.out.println("names.equals(friend) : " + names.equals(friend));
        // names.forEach((Consumer<? super String>) names);is not work in collection     
       

        names.clear();
        System.out.println("names.clear : " + names);
    }

}
// names.get() : abhi
// names.getFirst() : ashu
// names.getLast() : bhushan
// names : [ashu, vaishu, vedu, abhi, bhushan]
// names.hashCode() : -692825269
// names.size() : 5
// names.contains("ashu") : true
// names.remove("bhushan")true
// names.retainAll(names)false
// friend : [ashu, vaishu, vedu, abhi]        
// names : [ashu, vaishu, vedu, abhi]
// names.equals(friend) : true
// names.clear : []