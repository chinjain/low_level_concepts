package thread_problems;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class ProducerConsumer {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(10);

        Thread producer = new Thread(new Producer(queue));
        Thread c1 = new Thread(new Consumer(queue));
        Thread c2 = new Thread(new Consumer(queue));

        producer.start();
        c1.start();
        c2.start();
        producer.join();
        c1.join();
        c2.join();


    }
}


class Producer implements Runnable{

    private final BlockingQueue<Integer> queue;

    public Producer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 20; i++) {
                queue.put(i);
                System.out.println("Produced: " + i + " | Queue size: " + queue.size());
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer implements Runnable{
    private final BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    @Override
    public void run() {

        try{
            while (true){
                if(queue.isEmpty())
                    Thread.currentThread().interrupt();
                Integer it = queue.poll(2,TimeUnit.SECONDS);
                System.out.println("Consumed " + it);
                Thread.sleep(300);
            }
        } catch (Exception e){
            Thread.currentThread().interrupt();
        }

    }
}