package producer_consumer;

public class Producer implements Runnable{
    SharedResources sharedResources;

    public Producer(SharedResources sharedResources) {
        this.sharedResources = sharedResources;
    }

    @Override
    public void run() {
        System.out.println("Producer Thread : " + Thread.currentThread().getName());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        sharedResources.produce();
    }
}
