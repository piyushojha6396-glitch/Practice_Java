package ThreadDemo;

public class MyThread1 implements Runnable{
    @Override
    public void run() {
        for (int i=1;i<500;i++){
            System.out.println("Thread is running ----> "+Thread.currentThread().getName()+" -> "+i);

        }

    }
}
