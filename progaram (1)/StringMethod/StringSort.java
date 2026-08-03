public class StringSort {
    public static void main(String[] args) {
        String[] name=args;
        
        for(int i=0;i<=args.length;i++){
            for(int a=i+1;a<args.length;a++){
                if(args[i].charAt(0)>args[a].charAt(0)){
                    String tem=args[i];
                    args[i]=args[a];
                    args[a]=tem;

                }
            }
        }
        for(String arr:args){
            System.out.print(" " + arr);
        }

    }
}
