import java.util.ArrayList;

public class Remove {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<Integer>();
        num.add(11);
        num.add(22);
        num.add(33);
        num.add(44);
        num.add(55);

        num.remove(1);
        System.out.println(num.get(1));//33

        for(int a : num){
            
            System.out.println(a);
        }
// 11
// 33
// 44
// 55

    }
}
