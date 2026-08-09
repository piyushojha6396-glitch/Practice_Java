package ReturnDemo;

import java.util.concurrent.*;

public class SalaryService {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<Double> salaryTask = ()->{

            System.out.println("Calculating Salary by "+ Thread.currentThread().getName());
            Thread.sleep(5000);
            double salary = 100*Math.random();
            return salary;
        };

        Callable<String> email = ()->{

            System.out.println("Calculating email by "+ Thread.currentThread().getName());
            Thread.sleep(9000);

            return "hii piyush";
        };
        Future<Double> submit = executor.submit(salaryTask);

        System.out.println("HR doing Rangoli Work..");
        Double sal= submit.get();
        System.out.println("final salary "+sal);

        executor.shutdown();


    }

}
