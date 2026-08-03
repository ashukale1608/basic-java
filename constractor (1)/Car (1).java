class Car {
  String name;
  String company;
  int model;
  int weight;
  
  public static void main(String[] asdf){
     Car car1=new Car("Thar","TATA",2022,10_000);
     car1.show();
  }
  Car(String na,String com,int mo,int we){
     name=na;
     company=com;
     model=mo;
     weight=we;
  }
  void show(){
    System.out.println(" Car name is : " + name + "\n company : " + company + "\n model : " + model + "\n weight : " + weight);
  }

}
