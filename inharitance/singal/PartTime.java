package singal;

public class PartTime extends Emp {
    int salary=20_000;
    PartTime(String name,int ID){
        super(name, ID);
    }
    @Override
    void calculet(){
        System.out.println(name+" Your salary is : "+salary);
    }
}
