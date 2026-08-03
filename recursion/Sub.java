class Sub{
  static int sub1(int n,int m){
    if(m==0){
       return 1;
    }
    else{
      return (n-sub1(m-1));
    }
  }
  public static void main(String[] args){
    System.out.println(sub1(11,10));
  }
}
// give error