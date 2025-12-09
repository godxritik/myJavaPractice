package MultiThreading.MultiThreadingUsingRunnableInterface;

public class TestDaemon {
    public static void main(String[] args) {
        DaemonThreadExample task1  = new DaemonThreadExample();
        Thread t = new Thread(task1);
        t.setDaemon(true);
        t.start();

        System.out.println("Main Thread done !!");
    }


}
