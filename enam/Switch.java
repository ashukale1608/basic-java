public class Switch {
    public static void main(String[] args) {
        A a=A.Tuesday;
        switch (a){
            case Monday:
            System.out.println("Today is Monday !");

            break;

            case Tuesday:
            System.out.println("Today is Tuesday !");

            break;

            case Wednesday:
            System.out.println("Today is Wednesday !");

            break;

            case Thuesday:
            System.out.println("Today is Theuesday !");

            break;

            case Friday:
            System.out.println("Today is Friday !");

            break;

            case Saturday:
            System.out.println("Today is Saturday !");

            break;

            default:
            System.out.println("Today is Sunday");
        }
    }
}
enum A{
    Monday,Tuesday,Wednesday,Thuesday,Friday,Saturday,Sunday;
}
