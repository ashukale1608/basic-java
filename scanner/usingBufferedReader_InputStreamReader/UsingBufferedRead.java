package using;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class UsingBufferedRead {
    public static void main(String[] args) {
        InputStreamReader in=new InputStreamReader(System.in);
        BufferedReader bf= new BufferedReader(in);
        String a=null;
        try {
            a=bf.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(a);
    }
}
