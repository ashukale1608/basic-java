public class StudentIsIligibleOrNot{
    public static void main(String[] args) {
        Student ashu=new Student();
        Student ram=new Student("ram",23,45);
        Student sham=new Student("sham",76,98);
        
    }

}
class Student{
    int HSC;
    int ssc;
    Student(){
        System.out.println("Constractor is create ! ");
    }
    boolean isEligible(){
        if(HSC>60 && ssc>60)
            return true;
        else
            return false;
    }
    Student(String name, int hsc,int ssc){
        HSC=hsc;
        this.ssc=ssc;
        boolean eligible=isEligible();
        if(eligible==true)
           System.out.println(name+" is eligible !");
        else
           System.out.println(name + " is not eligible ! ");
           System.out.println("Thans!");

    }

}