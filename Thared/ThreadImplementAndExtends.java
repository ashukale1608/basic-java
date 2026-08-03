public class ThreadImplementAndExtends {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {

            Thread1 t1 = new Thread1();
            t1.start();
            try{
                Thread.sleep(4);
        }catch(Exception e){
            e.printStackTrace();
        }
            Thread t2 = new Thread(new Thread2());
            t2.start();
        }
    }
}

class Thread1 extends Thread {
    public void run() {
        try {
            System.out.println("hii");
            Thread.sleep(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread2 extends A implements Runnable {
    public void run() {
        try {
            System.out.println("Hello");
            Thread.sleep(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
class A{
    // do something
    // using implements we can extends another class
    // if we use extends thread class than we can not extends another class
}