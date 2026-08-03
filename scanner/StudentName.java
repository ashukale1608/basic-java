import java.util.Scanner;

public class StudentName {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        String[] studentName=new String[10]; 
        System.out.println("Enter 10 student name : ");
        for(int a=0;a<studentName.length;a++){
            studentName[a]=s.nextLine();
        }

        for(String allStudentName:studentName){
            System.out.print(allStudentName.toUpperCase()+ " ");

        }

    }

}
