public class Exm{
  String name;
  String age;
  float height;

  Exm(String name,String age,float height){
    this.name=name;
    this.age=age;
    this.height=height;
  }
  void show(){
    System.out.println(" name : "+name+"\n age : "+age+"\n height : "+height);
  }
  public static void main(String args[]){
    Exm a=new Exm("Cat","3 month",2);
    a.show();
  }
}