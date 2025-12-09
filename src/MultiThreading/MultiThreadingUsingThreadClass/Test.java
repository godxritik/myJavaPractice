package MultiThreading.MultiThreadingUsingThreadClass;

public class Test {
    public static void main(String[] args) {
        MultipleOf2 t1 = new MultipleOf2();
        MultipleOf5 t2 = new MultipleOf5();

        t1.start();
        t2.start();
    }

}
