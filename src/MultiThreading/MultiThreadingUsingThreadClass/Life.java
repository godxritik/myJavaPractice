package MultiThreading.MultiThreadingUsingThreadClass;

public class Life extends Thread{
    @Override
    public  void run(){
        System.out.println("RUNNING");
        try{
            Thread.sleep(1000);
        }catch (InterruptedException e){
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Life t1 = new Life();
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());

        try{
        Thread.sleep(100);
        }catch (InterruptedException e){
            System.out.println(e);
        }

        System.out.println(t1.getState());

        t1.join();
        System.out.println(t1.getState());


    }

}
