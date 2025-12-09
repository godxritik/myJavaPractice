package MultiThreading.ThreadMethods;

public class Thread2 extends Thread{
    int sum=0;
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + " is in " + Thread.currentThread().getState() + "state");
        for (int i =1; i<=300; i++){
            sum += i;
        }
        System.out.println(" the sum from thread 2 is " + sum);
        System.out.println( Thread.currentThread().getName() + " finished");
    }
}
