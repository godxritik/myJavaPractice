package MultiThreading.VolatileKeyword;



public class VolatileCounter {
//    here we have used volatile which forces each thread to directly read and write to the main memory
//    instead of caching them .

//    but in this scenario both threads can access it at same time so, the output will be unexpected
    private volatile int count = 0;

    public void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        VolatileCounter vc = new VolatileCounter();
        Thread t1 = new Thread(()->{
           for (int i =0; i<1000; i++){
               vc.increment();
           }
        });

        Thread t2 = new Thread(()->{
            for (int i =0; i<1000; i++){
                vc.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(vc.getCount());
    }

}
