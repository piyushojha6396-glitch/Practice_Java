package ThreadDemo;

public class MyThread implements Runnable{
    @Override
    public void run() {
        for (int i=1;i<6;i++){
            System.out.println("Thread is running ----> "+Thread.currentThread().getName());

        }

    }
}
