package thread_problems;

import java.util.concurrent.Semaphore;

public class PrintEvenOddSemaphone {

    private int number = 1;
    private int limit = 10;

    Semaphore odd = new Semaphore(1);
    Semaphore even = new Semaphore(0);

    public static void main(String[] args) {
        PrintEvenOddSemaphone printEvenOddSemaphone = new PrintEvenOddSemaphone();

        Thread t1 = new Thread(printEvenOddSemaphone::printOdd);
        Thread  t2 = new Thread(printEvenOddSemaphone::prinEvent);

        t1.start();
        t2.start();
    }

    void printOdd()  {
        while (number <= limit){
            odd.acquireUninterruptibly();
            System.out.println("Odd: " + number);
            number++;
            even.release();
        }
    }

    void prinEvent(){
        while (number <= limit){
            even.acquireUninterruptibly();
            System.out.println("Even: " + number);
            number++;
            odd.release();
        }
    }
}
