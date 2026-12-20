

public class MyRunnable implements Runnable {

    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {

       MyRunnable mt = new MyRunnable();

        Thread t = new Thread(mt);

        t.start();
    }
}