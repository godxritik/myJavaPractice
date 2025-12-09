package MultiThreading.MultiThreadingUsingRunnableInterface;


public class Test {
    public static void main(String[] args) throws InterruptedException {
        TableOf7 task1 = new TableOf7();
        TableOf11 task2 = new TableOf11();
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
//        t1.interrupt();
//        try{
//            Thread.sleep(3000);
//        }catch (InterruptedException e){
//            System.out.println(e);
//        }

        t2.start();

    }
}
