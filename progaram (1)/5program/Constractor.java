public class Constractor {
    String name;
    int age;
    int rollNo;
    Constractor(String name,int age){
        this.name=name;
        this.age=age;
    }
    Constractor(int rollNo){
        this.rollNo=rollNo;
    }
    void show(){
        System.out.println("name : "+name);
        System.out.println("Age : "+age);
        System.out.println("Roll no : " +rollNo);
    }
    public static void main(String[] args) {
        Constractor first=new Constractor("Ashu", 19)  ;
        Constractor second=new Constractor(19);
        first.show();
        second.show();

    }
}
