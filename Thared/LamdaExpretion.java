public class LamdaExpretion{
    public static void main(String args[]){
        Runnable first= ()-> {
            for(int a=0;a<100;a++){
                System.out.println("Hii");
                try{
                    Thread.sleep(13);
                }catch(Exception e){}

            }
        };
        Runnable second=()->{
            for(int a=0;a<100;a++){
                System.out.println("Hello");
                try{
                    Thread.sleep(13);
                }catch(Exception e){}
            }
        };
        Thread t1=new Thread(first);
        Thread t2=new Thread(second);
        t1.start();
        try{
            Thread.sleep(4);
        }catch(Exception e){}
        t2.start();
        

    }

}
