import java.util.ArrayList;
import java.util.function.Consumer;
public class StringInLength {
    public static void main(String args[]){
        Comparable com=new Comparable<String>(){

            public int compareTo(String s,String s1,String student){
                // int len=student.length();
                if(s1){
                    return 1;
                }else{
                    return -1;
                }
            }

            @Override
            public int compareTo(String o) {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'compareTo'");
            }         
        };
        ArrayList<String> student=new ArrayList<String>();
        student.add("Ashu");
        student.add("vaishu");
        student.add("vedu");        
        student.add("abhi");        
        student.add("bhushan");
        student.forEach((Consumer<? super String>) com);
    }
}
