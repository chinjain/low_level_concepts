package producer_consumer;

public class Consumer implements Runnable{
    SharedResources sharedResources;

    public Consumer(SharedResources sharedResources) {
        this.sharedResources = sharedResources;
    }

    @Override
    public void run() {
        System.out.println("Consumer Thread :" + Thread.currentThread().getName());
        try {
            sharedResources.consume();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
