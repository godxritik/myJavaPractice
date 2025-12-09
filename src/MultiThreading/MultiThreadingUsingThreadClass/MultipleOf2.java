package MultiThreading.MultiThreadingUsingThreadClass;

public class MultipleOf2 extends Thread {

    @Override
    public void  run(){
        for (int i =0 ; i<=200; i++){
            System.out.println("multiple of 2 " + 2*i);
        }
    }

}
