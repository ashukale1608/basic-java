public class Private{
  public static void main(String[] args){
    A a=new A();
    a.setAge(19);
    a.setName("Ashwini");
      System.out.println(a.getName()+" : "+a.getAge());   
  }
}

class A{
  private String name;
  private int age;
 
  int getAge(){
     return age;
  }
  void setAge(int age){
     this.age=age;
  }
  String getName(){
     return name;
  }
  void setName(String name){
     this.name=name;
  }
}