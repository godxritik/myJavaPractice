package MultiThreading.ManualLocking;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int balance = 1050;
    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount + " & acquiring lock");
        // trying to acquire a lock on resource
        try{
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if(balance >= amount){
                    try{
                        System.out.println(Thread.currentThread().getName() + " acquired lock and proceeding with withdrawal");
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + "'s withdrawal success, remaining balance is : " + balance);
                    }catch (Exception e){
                        Thread.currentThread().interrupt();
                    }finally {
                        lock.unlock();
                    }
                }else {
                    System.out.println("Error : Insufficient Balance" );
                }
            }else{
                System.out.println("Cannot acquire lock , try later :)");
            }
        }catch (Exception e){
            Thread.currentThread().interrupt();
        }
    }

    public void deposit(int amount){
        System.out.println(Thread.currentThread().getName() + " attempting to deposit " + amount);
        try{
            if (lock.tryLock(1000,TimeUnit.MILLISECONDS)){
                try{
                    System.out.println(Thread.currentThread().getName() + " acquired lock and proceeding with deposit");
                    balance += amount;
                    System.out.println(Thread.currentThread().getName() + " deposited the amount : " + amount);
                }catch (Exception e){
                    Thread.currentThread().interrupt();
                }finally {
                    lock.unlock();
                }
            }else{
                System.out.println("cannot acquire lock, try later");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

}
