interface Calculetor{
    int add(int num1,int num2);
}

public class InterfaceWithLamdba{
    public static void main(String[] args) {
        Calculetor cal=(int num1,int num2)->{  // we can not use multipule method in single lambda expression 
            return num1+num2;
        };
        int ans=cal.add(2, 2);
        System.out.println("Addition of two number : "+ans);
    }
}