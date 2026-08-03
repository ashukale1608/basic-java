
public class FirstThraed {
    public static void main(String args[]) {
        First f = new First();
        Second c = new Second();
            
            Thread t1 = new Thread(f);
            Thread t2 = new Thread(c);

        t1.start();
        try{
            Thread.sleep(4);
        }catch(Exception e){
            e.printStackTrace();
        }
        t2.start();

    }

}

class First extends Thread {
    public void run() {
        for (int a = 0; a < 100; a++) {
            System.out.println("hii ");
            try {
                Thread.sleep(14);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

class Second extends Thread {
    public void run() {
        for (int a = 0; a < 100; a++) {
            System.out.println("Good Morning!");
            try {
                Thread.sleep(14);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}