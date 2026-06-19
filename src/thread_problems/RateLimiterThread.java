package thread_problems;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class RateLimiterThread {


    private final Semaphore semaphore = new Semaphore(5);
    private final ExecutorService executor =
            Executors.newFixedThreadPool(20);

    public static void main(String[] args) {

        RateLimiterThread thread = new RateLimiterThread();


        for(int i = 0; i < 20; i++){
           String reqId = "request - call" + i;
           thread.handleRequest(reqId);
        }
    }


    public void handleRequest(String reqId){

        executor.submit(() -> {
            try {
                semaphore.acquire();  // permit lo — full? → wait
                try {
                    System.out.println("Processing: " + reqId
                            + " | Active: " + (5 - semaphore.availablePermits()));
                    Thread.sleep(5000); // simulate processing
                } finally {
                    semaphore.release();  // permit wapas karo
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        });

    }
}
