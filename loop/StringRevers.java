public class StringRevers {
    String revers(String string){
        String revers="";
        for(int a=0;a<string.length();a++){
            revers = string.charAt(a)+revers;
        }
        return revers;
    }
    public static void main(String args[]){
        String string=args[0];
        StringRevers obj=new StringRevers();
        System.out.println(obj.revers(string));
    }
}
