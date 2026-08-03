
public class Private{
  public static void main(String[] args){
    ABC a=new ABC();
    System.out.println(a.getAge()+" : "+a.getName());
  }
}

class ABC{
  private String name;
  private int age;
  ABC(){
    age=19;
    name="Ashwini";
  }
  int getAge(){
     return age;
  }
  String getName(){
     return name;
  }
}
  