package producer_consumer;

public class Main {

    public static void main(String[] args) {
        SharedResources sharedResources = new SharedResources();

        Thread producer = new Thread(new Producer(sharedResources));
        Thread consumer = new Thread(new Consumer(sharedResources));

        producer.start();
        consumer.start();

        System.out.println("Main ended");
    }
}
