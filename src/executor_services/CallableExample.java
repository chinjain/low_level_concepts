package executor_services;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample {

    public static void main(String[] args) {

        ExecutorService exs = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            System.out.println("Task: Calculating sum in background...");
            int a = 10;
            int b = 20;
            Thread.sleep(2000);
            return a + b;
        };

        Future<Integer> integerFuture = exs.submit(task);

        System.out.println("Main: Doing other work while task runs...");

        try {
            Integer result = integerFuture.get();
            System.out.println("Main: Got result: " + result);
        } catch (Exception e){
            //
        } finally {
            exs.shutdown();
        }
    }
}
