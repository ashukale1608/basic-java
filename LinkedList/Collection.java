import java.util.Collections;
import java.util.LinkedList;
import java.util.Comparator;

// import javax.swing.text.html.HTMLDocument.Iterator;

public class Collection {
    public static void main(String[] args) {
        LinkedList<Integer> num = new LinkedList<Integer>();
        Comparator<Integer> com=new Comparator<Integer>() {
            public int compare(Integer i,Integer j){
                if(i%10>j%10)
                    return 1;
                else
                    return -1;
                
            }
                      
        };
        num.add(92);
        num.add(32);
        num.add(36);
        num.add(31);
        num.add(90);
        
       
        
         
        for(int a : num){
            System.out.println(a);
        }
        Collections.sort(num,com);// compare with last num means num is 23 (2'3') than copare 3
        // Collections.sort(num);
        for(int a : num){
            System.out.println("using Collections with int : " + a);
        }

    }
    
}
