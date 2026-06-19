package thread_problems;

import java.util.concurrent.locks.ReentrantLock;

public class PrintEvenOdd {

    private int number = 1;
    private final int limit = 10;

    public static void main(String[] args) {
        PrintEvenOdd printEvenOdd = new PrintEvenOdd();
        ReentrantLock lock = new ReentrantLock();

        Thread t1 = new Thread(() -> {
            try {
                printEvenOdd.printEven();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"EVEN-Thread");

        Thread t2 = new Thread(() -> {
            try {
                printEvenOdd.printOdd();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "ODD-Thread");

        t1.start();t2.start();

    }

    public synchronized void printOdd() throws InterruptedException {
        while (number < limit){
            if(number % 2 == 0){
                wait();
            } else {
                System.out.println(Thread.currentThread().getName() +" " + number++);
                notifyAll();
            }
        }
    }

    public synchronized void printEven() throws InterruptedException {
        while (number < limit){
            if(number % 2 != 0){
                wait();
            } else {
                System.out.println( Thread.currentThread().getName() + " " + number++);
                notifyAll();
            }
        }
    }
}


