package MultiThreading.ThreadMethods;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        t1.setName("ritik");
        t2.setName("kunal");
        t1.start();
        t2.start();
        t2.join();

    }


}
