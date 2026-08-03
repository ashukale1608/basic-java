package singal;

public class Emp {
    String name;
    int ID;
    Emp(String name,int ID){
        this.name=name;
        this.ID=ID;
    }
    void calculet(){
        System.out.println(name+" Your salary is not fixed.");
    }
    public static void main(String[] args) {
        FulTime f=new FulTime("Ashu", 1);
        PartTime p=new PartTime("ved", 2);
        f.calculet();
        p.calculet();        
    }
}
