package MultiThreading.AtomicKeyword;
import java.util.concurrent.atomic.AtomicInteger;


public class AtomicCounter {
//    here we have used Atomic class called AtomicInteger which allows only one thread to perform the operation at a time without using locks and synchronized keyword
//    this class provides some inbuilt methods

//    There are also some more similar classes for other datatypes also such
//    AtomicInteger
//    AtomicBoolean
//      AtomicLong
//    AtomicIntegerArray
//    and some more

    private AtomicInteger count = new AtomicInteger(0);

    public void increment(){
        count.getAndIncrement();
    }

    public int getCount(){
        return count.get();
    }

    public static void main(String[] args) throws InterruptedException {
        AtomicCounter ac = new AtomicCounter();
        Thread t1 = new Thread(()->{
            for (int i =0; i<1000; i++){
                ac.increment();
            }
        });

        Thread t2 = new Thread(()->{
            for (int i =0; i<1000; i++){
                ac.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(ac.getCount());
    }

}
