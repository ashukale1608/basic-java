import java.util.Scanner;
public class Mark1{
  public static void main(String args[]){
     Scanner s=new Scanner(System.in);
     System.out.print("Enter your name : ");
     String name=s.nextLine();
     float marks[]=new float[6];
     float totalMarks=0;
     for(int a=0;a<6;a++){
        System.out.print("Enter your "+(a+1)+" subject marks : ");
        marks[a]=s.nextFloat();
        totalMarks=marks[a]+totalMarks;
     }
     System.out.println("Your total marks are : "+totalMarks);
     float precentage=(totalMarks/600)*100;

     System.out.println("Your precentage are : "+precentage);

     if(precentage>75 && precentage<=100){
        System.out.println(name +" is have A gread!");
     }
     else if(precentage>35 && precentage<=55){
        System.out.println(name + " is have C gread!");
     }
     else if(precentage>55 && precentage<=75){
        System.out.println(name + " is have B gread!");
     }else{
        System.out.println(name + " is fail!");
     }

     
  }
}