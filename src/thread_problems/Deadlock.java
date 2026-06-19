package thread_problems;

public class Deadlock {

    public static final Object o1 = new Object();
    public static final Object o2 = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (o1){
                try {
                    System.out.println("Thread 1: Locked resource1");
                    try {
                        Thread.sleep(10_0_0); // Simulate some work
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("Thread 1: Waiting for resource2");
                    synchronized (o2) {
                        System.out.println("Thread 1: Locked resource2");
                    }
                } catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        Thread t2 = new Thread(() -> {
           synchronized (o2){
               try {
                   System.out.println("Thread 2 : Locked resource 2");
                   Thread.sleep(1000);
               } catch (Exception e){
                   e.printStackTrace();
               }
               System.out.println("Thread 2 : Waiting for resources 1");
               synchronized (o1){
                   System.out.println("Thread 1: Locked resource2");
               }
           }
        });

        t1.start();
        t2.start();
    }
}
