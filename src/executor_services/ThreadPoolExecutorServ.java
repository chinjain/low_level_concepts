package executor_services;

import java.util.concurrent.*;

public class ThreadPoolExecutorServ {

    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(3,5,1, TimeUnit.HOURS,new ArrayBlockingQueue<>(10)
        , new CustomThreadFactory(), new CustomeRejectHandler());

        executor.allowCoreThreadTimeOut(true);

        CompletableFuture<Integer> res = CompletableFuture.supplyAsync(() ->{
            System.out.println();
            return 10;
        },executor).thenApply((a) -> {
            return a + 10;
        });

        System.out.println(res);


        for(int i = 0; i < 25; i++){
            executor.submit(() -> {
              try {
                  Thread.sleep(5000);
                  System.out.println("Thread name: " + Thread.currentThread().getName());
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }
            });
        }
        executor.shutdown();
    }
}

class CustomeRejectHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Task denied : " + r.toString());
    }
}

class CustomThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        Thread t = new Thread(r);
        t.setPriority(Thread.NORM_PRIORITY);
        t.setDaemon(false);
        return t;
    }
}
