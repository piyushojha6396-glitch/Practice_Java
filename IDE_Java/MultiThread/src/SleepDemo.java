class SleepThread extends Thread{
    @Override
    public void run() {
        for(int i=1;i<=5;i++){
            System.out.println(getName()+" ----"+i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class SleepDemo {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        SleepThread t1 = new SleepThread();
        SleepThread t2 = new SleepThread();
        t1.setName("child");
        t1.start();

    }
}
