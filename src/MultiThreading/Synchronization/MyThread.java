package MultiThreading.Synchronization;

public class MyThread extends Thread {
    private final Counter counter;

    public MyThread(Counter counter){
        this.counter = counter;
    }

    @Override
    public void  run(){
        for (int i=1; i<=500; i++){
            counter.increment();
        }

    }

}
