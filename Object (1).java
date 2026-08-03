class Some
{
  int Add(int a, int b)
  {
    return a+b;
  }
}
class Object
{
  public static void main(String[] args)
  {
    Some a=new Some();
    int adding=a.Add(3,4);
    System.out.println(adding);
  }
}