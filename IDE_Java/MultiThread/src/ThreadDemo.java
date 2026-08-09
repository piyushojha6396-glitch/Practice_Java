
class MyThread1 extends Thread{
    @Override
    public void run() {
        //System.out.println("Thread child class");
        for (int i = 0; i < 10; i++) {
            System.out.println("child");
        }
    }
}


public class ThreadDemo {

    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        t1.start();
        for (int i = 0; i < 10; i++) {
            System.out.println("main ");

        }
    }
}

