public class Building 
{
    long length = 500l;
    long width = 300l;
    public long area(){
        return length * width ;
    }
    public static void main(String[] args) 
    {
        Building b = new Building();
        long ar = b.area();
        System.out.println("Arae of Building are : " + ar);
        double tax = (double)(ar*23.75d);       
        System.out.println("tax : " + tax);
    }
}
