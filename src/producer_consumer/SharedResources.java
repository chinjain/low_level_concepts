package producer_consumer;

public class SharedResources {

    boolean itemAvailable = false;

    public void produce(){
        synchronized (this){
            System.out.println("Producer thread is producing  " + Thread.currentThread().getName());
            itemAvailable = true;
            notifyAll();
        }
    }

    public synchronized void consume() throws InterruptedException {
        System.out.println("Consumer thread is consuming " + Thread.currentThread().getName());
        while (!itemAvailable){
            System.out.println("Thread is in wait state " + Thread.currentThread().getName());
            wait();
        }
        itemAvailable = false;
        notifyAll();
    }
}
