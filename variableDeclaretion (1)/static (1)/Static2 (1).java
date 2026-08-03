public class Instance1 {
   static String name;
   static int age;
   static int RollNo;

   public Instance1(String n, int a, int r) {
       name = n;
       age=a;
       RollNo=r;
   }
   public void Studant() {
       System.out.println("Studant Name: " + name);
       System.out.println("Studant Roll No: " + RollNo);
       System.out.println("Studant Age: " + age);
   }
   public static void main(String args[]) {
       Instance1 a = new Instance1("Ashwini" , 19, 19);
       a.Studant();
       Instance1 b=new Instance1("Sakshi" , 20, 44);
       b.Studant(); 
   }

}


