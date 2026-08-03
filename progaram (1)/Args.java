public class Args {
    void add(int n1, int n2){
        System.out.println("number1 + number2 : " + (n1+n2));
    }
    void div(int n1, int n2){
        System.out.println("number1 / number2 : " + (n1/n2));
    }
    void mul(int n1, int n2){
        System.out.println("number1 * number2 : " + (n1*n2));
    }
    void sub(int n1, int n2){
        System.out.println("number1 - number2 : " + (n1-n2));
    }
    public static void main(String args[]) {
        String a = args[0];
        String a1 = args[1];
        int n1 = Integer.parseInt(a);
        int n2 = Integer.parseInt(a1);   
        System.out.println("number1 is " + n1 + "\n" + "number2 is " + n2);  

        Args obj = new Args();
        obj.add(n1, n2);
        obj.div(n1, n2);
        obj.sub(n1, n2);
        obj.mul(n1, n2);

    }
}
