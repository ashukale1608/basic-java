public class Functional1 {
    public static void main(String[] args){
        Show s = new Show(){
            public void show(){
                System.out.println("using anonymous class in  show !");
            }
        };
        s.show();
        Show s1 = () -> {
                System.out.println("using lambda expretion in show !");
        };

        s1.show();


    }
}

@FunctionalInterface
interface Show{
    void show();
    // void some();
}
