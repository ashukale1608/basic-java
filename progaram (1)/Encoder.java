import java.util.Scanner;
public class Encoder {
    String encoder(char a){
        if(a=='A')
        {
            return "##";
        }
        if(a=='B')
        {
            return "@@";
        }
        if(a=='C')
        {
            return "&&";
        }
        else{
            return null;
        }

    }
    public static void main(String[] args) {

        Encoder e = new Encoder();

        String output = e.encoder('A');
        if(output.equals(null)){

        }else{
            System.out.print(output);
        }

        output = e.encoder('B');
        if(output.equals(null)){

        }else{
            System.out.print(output);
        }

        output = e.encoder('c');
        if(output.equals(null)){

        }else{
            System.out.print(output);
        }

        output = e.encoder('D');
        if(output.equals(null)){

        }else{
            System.out.print(output);
        }




    }
}
