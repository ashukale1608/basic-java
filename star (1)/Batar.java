public class Batar {
    public static void main(String[] args) {
        int count = 5;
        for (int a = 0; a < count; a++) {
            for (int b = 0; b <= a; b++) {
                System.out.print("*");
            }
            for (int b = count; b > a; b--) {
                if(b%2==0){
                    if(b==2){
                        System.out.print("  ");
                    }else{
                      System.out.print("@");
                    }
                }     
                else
                    System.out.print("  ");
            }
            for (int b = 0; b <= a; b++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int a = 0; a < count; a++) {
            for (int b = count; b > a; b--) {
                System.out.print("*");
            }
            for (int b = 0; b <= a; b++) {
                System.out.print("  ");
            }
            for (int b = count; b > a; b--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
