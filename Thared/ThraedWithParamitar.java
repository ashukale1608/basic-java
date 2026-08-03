// import java.time.LocalTime;
/**
 * ThraedDemo
 */
public class ThraedWithParamitar {

    public static void main(String[] args) {
        String[] name={"ashu","vaishu","vedu","niku","gauri","ashu","vaishu","vedu","niku","gauri"};
        Runnable first = () -> {
            for (int i = 0; i < name.length; i++) {
                System.out.print("hii ");
                try {
                    Thread.sleep(13);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        };
        Runnable second = () -> {
            for (int i = 0; i < name.length; i++) {
                System.out.print(name[i]+"  ");
                try {
                    Thread.sleep(13);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        };
        Runnable thard=()->{
            // LocalTime t=LocalTime.now();
            for(int i=0;i<name.length;i++){
                System.out.println("hello");
                 try{
                    Thread.sleep(13);
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
           
        };
        Thread t1=new Thread(first);
        Thread t2=new Thread(second);
        Thread t3=new Thread(thard);
        t1.start();
        try {
            Thread.sleep(4);
        } catch (Exception e) {
            e.printStackTrace();
        }
        t2.start();
        try{
            Thread.sleep(4);
        }catch(Exception e){
            e.printStackTrace();
        }
        t3.start();
    }
}