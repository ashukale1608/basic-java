    import java.util.Scanner;

public class Parsentage {

    public static void main(String a[])
    {
        Scanner s=new Scanner(System.in);

        System.out.print("Enter your name : ");
        String name= s.nextLine();
                
        A m=new A();

        float  e= m.enterYourMark();
         
        float ans=m.parsentage(e);
     
        System.out.println(name + " Your percentage are : " + ans);
        System.out.println( m.ifElse(ans));
    }
}
class A{


    public float parsentage(float total)
    {
       return (total/600)*100;
    } 

    public float enterYourMark()
    {
        Scanner s=new Scanner(System.in);

        System.out.print("Enter Marathi mark : ");
        float marathi=s.nextFloat();

        System.out.print("Enter English mark : ");
        float english =s.nextFloat();

        System.out.print("Enter Math mark : ");
        float math =s.nextFloat();

        System.out.print("Enter Eco mark : ");
        float eco =s.nextFloat();

        System.out.print("Enter A/C mark : ");
        float A_C =s.nextFloat();

        System.out.print("Enter Hindi mark : ");
        float hindi =s.nextFloat();
 
        float totalMark = marathi + A_C + hindi + eco + english + math;
        System.out.println("Total Mark are : " + totalMark);

        return totalMark;
    }

    public String ifElse(float ans){
        if(ans<35){
            return "Your are fail !";
        }
        else if(ans>=35 || ans <= 40){
            return "Your pass !";
        }
        else if(ans > 40 || ans <= 70){
            return "you got second class !";
        }
        else{
            return "you got first class !";
        }
    }
    
          
    
}
    

