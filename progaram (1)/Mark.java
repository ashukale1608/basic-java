import java.util.Scanner;

public class Mark{
    public float mark(float total){
       return (total/600)*100;
    }

    public static void main(String a[]){
        Scanner s=new Scanner(System.in);

        System.out.print("Enter your name : ");
        String name= s.nextLine();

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
    
        Mark m=new Mark();
         
        float ans=m.mark(totalMark);
     
        System.out.println(name + " Your percentage are : " + ans);

        if(ans>=35){
            System.out.println(name + " your pass !");
        }
        else{
            System.out.println(name + " your fail !");
        }
          
    }
}