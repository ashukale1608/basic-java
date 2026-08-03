class Farmar{
  public static void main(String[] args){
     Farmar farmar=new Farmar("Santosh",12,30,9_000);
     farmar.show();
  }
  String name;
  int cow;
  int milk;
  int income;
  
  Farmar(String name,int cow,int milk,int income){
    this.name=name;
    this.cow=cow;
    this.milk=milk;
    this.income=income;
  }
  void show(){
    System.out.println(" Farmar \n name : "+name+"\n cow : "+cow+"\n milk : "+milk+"\n income : "+income);
  }
}