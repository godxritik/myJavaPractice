package MultiThreading.MultiThreadingUsingRunnableInterface;


public class DaemonThreadExample implements Runnable{
    @Override
    public void run(){
        try{
            System.out.println("Daemon running -- going to sleep");
            Thread.sleep(3000);
        }catch (InterruptedException e){
            System.out.println(e);
        }

        System.out.println("daemon completed");
    }
}
