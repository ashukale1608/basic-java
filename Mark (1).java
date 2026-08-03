import java.util.Scanner;

class Ex1{
   public static void main(String[] args){
        Scanner a=new Scanner (System.in);

        System.out.print("Enter your name : ");
        String name=a.nextLine();
         
        System.out.print("Enter your math mark : ");
        float math=a.nextFloat();

        System.out.print("Enter your marathi mark : ");
        float marathi=a.nextFloat();

        System.out.print("Enter your A/c mark : ");
        float ac=a.nextFloat();

        System.out.print("Enter your Eco mark : ");
        float eco=a.nextFloat();

        System.out.print("Enter your Hindi mark : ");
        float hindi=a.nextFloat();
     
        float mark=math + marathi + ac + eco + hindi;
        System.out.println(mark + " your total mark . "); 
  
        float parsenteg= (mark*100 )/ 5;
        System.out.println(parsenteg +" your parsenteg . ");
    } 
}
        