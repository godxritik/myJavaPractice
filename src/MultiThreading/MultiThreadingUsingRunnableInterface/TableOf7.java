package MultiThreading.MultiThreadingUsingRunnableInterface;

public class TableOf7 implements Runnable{

    @Override
    public void run() {
//        try{
//            Thread.sleep(2000);
//        }catch (InterruptedException e){
//            System.out.println(e);
//        }
        for (int i=1; i <=20; i++){
            System.out.println("multiple of 7 " + 7*i);
            Thread.yield();

        }
    }
}
