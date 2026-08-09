class Mythread3 extends Thread {
    int sum = 0;
    @Override
    public void run() {
        for (int i = 0; i <= 10; i++) {
            sum += i;

        }
        System.out.println(sum);
    }
}
public class Problem {
    public static void main(String[] args) {
        Mythread3 thread1 = new Mythread3();
        Mythread3 thread2 = new Mythread3();
        thread1.start();
        thread2.start();
    }
}
