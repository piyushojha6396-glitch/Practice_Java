package ThreadGroup;

public class MyThread extends Thread{
    public MyThread(ThreadGroup group, String name){
        super(group,name);
    }
    @Override
    public void run() {

        System.out.println("Thread running in thread "+Thread.currentThread().getName()
        + "Group: "+Thread.currentThread().getThreadGroup().getName());
    }

}
