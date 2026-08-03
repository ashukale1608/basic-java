package singal;

public class FulTime extends Emp{
    int salary=30_000;
    FulTime(String name,int ID){
        super(name, ID);
    }
    @Override
    void calculet(){
        System.out.println(name + " Your salary is : "+salary);
    }
    
}
