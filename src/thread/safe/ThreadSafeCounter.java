package thread.safe;

import java.util.concurrent.atomic.AtomicInteger;

public class ThreadSafeCounter {

    static AtomicInteger counter = new AtomicInteger(0);
//    private static int counter = 0;

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
          for(int i = 0; i < 10000; i++){
              System.out.println("Thread name: " + Thread.currentThread().getName());
              counter.incrementAndGet();
          }
        };

        Runnable decrementTask = () -> {
            for(int i = 0; i < 10000; i++){
                System.out.println("Thread name: " + Thread.currentThread().getName());
                counter.decrementAndGet();
            }
        };

        Thread inc = new Thread(task);
        Thread inc2 = new Thread(task);
        Thread dec2 = new Thread(decrementTask);
        Thread dec = new Thread(decrementTask);

        inc2.start();dec2.start();inc2.join();dec2.join();
        inc.start();dec.start();inc.join();dec.join();
        System.out.println(counter);
    }
}
