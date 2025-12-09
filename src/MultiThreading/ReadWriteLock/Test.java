package MultiThreading.ReadWriteLock;

public class Test {
    public static void main(String[] args)  throws InterruptedException{
        ReadWriteCounter counter  = new ReadWriteCounter();

        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for (int i =1; i<=10; i++){
                    System.out.println(Thread.currentThread().getName() + " read " + counter.getCount());
                }
            }
        };

        Runnable writeTask = new Runnable() {
            @Override
            public void run() {
                for(int i=1; i<=10; i++){
                    counter.increment();
                    System.out.println(Thread.currentThread().getName() + " incremented");
                }
            }
        };

        Thread writerThread1 = new Thread(writeTask);
        Thread writerThread2 = new Thread(writeTask);
        Thread readerThread1 = new Thread(readTask);
        Thread readerThread2 = new Thread(readTask);

        writerThread1.start();
        writerThread2.start();
        readerThread1.start();
        readerThread2.start();

        writerThread1.join();
        writerThread2.join();
        readerThread1.join();
        readerThread2.join();

        System.out.println("final count is  : " + counter.getCount());


    }
}
