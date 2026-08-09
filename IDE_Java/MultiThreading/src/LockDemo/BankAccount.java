package LockDemo;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private Integer balance= 1000;
    //private final Lock lock =  new ReentrantLock();
    private final Lock lock =  new ReentrantLock(true);

    void withdraw(int amount) {
        lock.lock();
        try{
            System.out.println(Thread.currentThread().getName()+" entered");
            balance -= amount;
            System.out.println("Balance after withdraw: "+balance);
        }
        catch (Exception e){

        }
        finally {
            lock.unlock();
        }
    }
}
