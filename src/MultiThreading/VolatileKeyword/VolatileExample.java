package MultiThreading.VolatileKeyword;

class SharedObj {
    private volatile boolean flag = false;

    public  void setFlagTrue(){
        this.flag = true;
        System.out.println("flag is set to true");
    }

    public void printIfFlagTrue(){
        while(!flag){

        }
        System.out.println("Flag is true");
    }
}

public class VolatileExample {
    public static void main(String[] args) throws InterruptedException {
        SharedObj obj = new SharedObj();
        Thread t1 = new Thread(()->{
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            obj.setFlagTrue();
        });

        Thread t2 = new Thread(()->{
            obj.printIfFlagTrue();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

    }
}
