package thread_problems;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PrintNumberWithNThreads {

    public static void main(String[] args) {
        final int N = 3;
        final int MAX = 10;
        Printer printer = new Printer(MAX, N);
//        for(int i = 0; i < N; i++){
//            int threadId = i;
//            new Thread(() -> printer.print(threadId)).start();
//        }

        NumberPrinter  numberPrinter = new NumberPrinter(MAX, N);

        for(int i = 0; i < N; i++){
            int threadId = i;
            new Thread(() -> {
                try {
                    numberPrinter.print(threadId);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }
    }

}

class NumberPrinter{
    private int number = 1;
    private final int max;
    private final int n;
    private Lock lock = new ReentrantLock();
    private Condition[] conditions;

    public NumberPrinter(int max, int n) {
        this.max = max;
        this.n = n;
        conditions = new Condition[n];

        for(int i = 0; i < n; i++){
            conditions[i] = lock.newCondition();
        }
    }

    public void print(int id) throws InterruptedException {
        lock.lock();
        try{
            while (number <= max){
                while (number % n != id){
                    conditions[id].await();
                }

                System.out.println("Thread- " + id + "->" + number++);
                conditions[(id+1) % n].signal();
            }
        } finally {
            lock.unlock();
        }
    }
}

class Printer{
    private int number = 1;
    private final int max;
    private final int nThreads;

    public Printer(int max, int nThreads) {
        this.max = max;
        this.nThreads = nThreads;
    }

    public synchronized void print(int threadId){
        while (number <= max){
            while (number % nThreads != threadId){
                try{
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            if (number <= max) {
                System.out.println(
                        "Thread-" + threadId + " -> " + number++);
                notifyAll();
            }
        }
    }
}
