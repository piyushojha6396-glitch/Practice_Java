class JoinThread extends Thread{
    @Override
    public void run() {
        for(int i=0;i<=5;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("child Thread");
        }
    }
}
public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        JoinThread jt = new JoinThread();
        jt.start();
        jt.join();
        for(int i=0;i<=5;i++){
            System.out.println("main Thread");
        }

    }
}
