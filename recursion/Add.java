class Add{
  static int Method(int n){
    if(n==0){
      return 0;
    }
    else{
      return (n+Method(n-1));
    }
  }
  public static void main(String[] args){
     System.out.println(Method(5));
  }
}