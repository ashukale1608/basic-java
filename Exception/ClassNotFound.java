public class ClassNotFound {
    static{
        System.out.println("Class is found !");
    }
    
    public static void main(String[] args)  {
        
       
        System.out.println("Hey I am hear!");
    }
}
class A{
    void show(){
        try{
            Class.forName("ClassNotFound");
        }
        catch(ClassNotFoundException e){
            System.out.println("class is not found !");

        }

    }
}
