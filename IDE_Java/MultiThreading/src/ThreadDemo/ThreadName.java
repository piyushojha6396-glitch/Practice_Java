package ThreadDemo;


public class ThreadName {
    public static void main(String[] args) {
        MyThread task = new MyThread();
        Thread t1 = new Thread(task);

        //getting name of thread
        String name = t1.getName(); // default name
        System.out.println("default name of thread : "+ name);

        System.out.println("line executed by thread --> "+Thread.currentThread().getName());

        // setting the name of the thread
        t1.setName("MyThread-0");
        String updateName= t1.getName();
        System.out.println("update name of thread : "+ updateName);
    }
}
