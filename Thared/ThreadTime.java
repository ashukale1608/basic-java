import java.time.LocalTime;
public class ThreadTime {
    public static void main(String[] args) {
        Runnable time=()->{
            for(int a=0;a<10;a++){
                LocalTime t=LocalTime.now();
                System.out.println(t);
                try{
                    Thread.sleep(1300);
                }catch(Exception e){e.printStackTrace();}

            }
        };
        Runnable wish=()->{
            for(int a=0;a<10;a++){
                System.out.println("Hello");
                try {
                    Thread.sleep(1300);
                } catch (Exception e) {e.printStackTrace();}
            }
        };
        Thread t1=new Thread(time);  
        Thread t2=new Thread(wish);
        
        t1.start();
        try{
            Thread.sleep(1300);
        }catch(Exception e){e.printStackTrace();}
        t2.start();
    }    
}

