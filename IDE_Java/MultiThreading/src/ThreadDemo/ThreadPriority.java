package ThreadDemo;

public class ThreadPriority {
    public static void main(String[] args) {
        MyThread1 task = new MyThread1();
        Thread t0= new Thread(task);
        Thread t1= new Thread(task);

        //set priority
        t0.setPriority(Thread.MIN_PRIORITY);  //1
        t1.setPriority(Thread.MAX_PRIORITY);  //10

        t0.start();

        t1.start();

    }
}
