package MultiThreading.MultiThreadingUsingThreadClass;

public class MultipleOf5 extends Thread {

    @Override
    public void  run(){
        for (int i =0 ; i<=200; i++){
            System.out.println("multiple of 5 " + 5*i);
        }
    }

}
