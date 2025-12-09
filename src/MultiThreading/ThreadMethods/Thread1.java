package MultiThreading.ThreadMethods;

public class Thread1 extends Thread {
    int sum=0;
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + " is in " + Thread.currentThread().getState() + "state");
        for (int i =1; i<=100; i++){
            sum += i;
        }
        System.out.println(" the sum from thread 1 is " + sum);
        System.out.println( Thread.currentThread().getName() + " finished");

    }
}
