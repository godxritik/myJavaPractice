package MultiThreading.ManualLocking;

public class Test {
    public static void main(String[] args) {
    BankAccount hdfc = new BankAccount();

    Runnable task1 = () -> hdfc.withdraw(500);  //lambda expression of anonymous Inner class implementation


        // this runnable is implementing run method using anonymous Inner class === above lambda expression
    Runnable task2 = new Runnable() {
        @Override
        public void run() {
            hdfc.deposit(500);
        }
    };


    Thread t1 = new Thread(task1 , "Ritik");
//    Thread t2 = new Thread(task1, "Pradumn");
//    Thread t3 = new Thread(task2 , "Ritik");
    Thread t4 = new Thread(task2, "Pradumn");

    t1.start();
//    t2.start();
//    t3.start();
    t4.start();

    }
}
