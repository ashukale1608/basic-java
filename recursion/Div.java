class Fact{
  int fact(int n){
    if(n==1){
      return 1;
    }
    else{
      return (n/fact(n-1));
    }
  }
  public static void main(String[] args){
    Fact a=new Fact();
    System.out.println(a.fact(45));
  }
}