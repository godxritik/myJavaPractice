package MultiThreading.MultiThreadingUsingRunnableInterface;

import java.beans.IntrospectionException;

public class TableOf11 implements Runnable{
    @Override
    public void run() {


        for (int i=1; i <=20; i++){
//        try{
//            Thread.sleep(500);
//        }catch (InterruptedException e){
//            System.out.println(e);
//        }
            System.out.println("multiple of 11 " + 11*i);
        }
    }
}
