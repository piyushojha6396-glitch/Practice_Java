package LockDemo;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LockDemo {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        BankAccount account = new BankAccount();

        executorService.submit(()->account.withdraw(500));
        executorService.submit(() -> {account.withdraw(400);});
        executorService.submit(() -> {account.withdraw(100);});

        System.out.println("I am doing something..");
        executorService.shutdown();
    }
}
