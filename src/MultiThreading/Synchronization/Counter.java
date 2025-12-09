package MultiThreading.Synchronization;

public class Counter {
    private  int count =0; //shared resource

    // synchronized keyword allows only one thread at a time to access the method declared as synchronized
    public synchronized void increment(){
        count++;
    }

    public  int getCount(){
        return count;
    }
}
