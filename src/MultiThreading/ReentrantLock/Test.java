package MultiThreading.ReentrantLock;

public class Test {
    public static void main(String[] args) {
        ReentrantExample obj = new ReentrantExample();
        Runnable task1 = new Runnable() {
            @Override
            public void run() {
                obj.outerMethod();
            }
        };

        Thread t1 = new Thread(task1, "Ritik");
        Thread t2 = new Thread(task1, "bihari");

        t1.start();

        t2.start();


    }
}
