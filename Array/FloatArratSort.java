import java.util.Arrays;

public class FloatArratSort {
    public static void main(String[] args) {
        float num[]={1.3f,1.4f,1.1f,1.2f,1.5f};
        for(float n:num){
            System.out.println(n);
        }
        Arrays.sort(num);
        System.out.println();
        for(float n:num){
            System.out.println(n);
        }
    }
}
