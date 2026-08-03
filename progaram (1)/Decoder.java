import java.util.Scanner;

public class Decoder 
{

    public static void main(String[] args) 
    {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter any code : ");
        String str = s.nextLine(); 
        
        System.out.println(decoder(str));
    }

    static char decoder(String str)
    {
        if(str.equals("!!"))
        {
            return 'A';
        }
        else if(str.equals("@@"))
        {
            return 'B';
        }
        else if(str.equals("##"))
        {
            return 'C';
        }
        else if(str.equals("$$"))
        {
            return 'D';
        }
        else if(str.equals("!"))
        {
            return 'a';
        }
        else if(str.equals("@"))
        {
            return 'b';
        }
        else if(str.equals("#"))
        {
            return 'c';
        }
        else if(str.equals("$"))
        {
            return 'd';
        }
        else
        {
            return 0;
        }

    }
    
}

