package thread_problems;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PrintABC {

    public static void main(String[] args) {

        ABCPrinter printer = new ABCPrinter(3);

//        new Thread(() -> printer.printer('A',0)).start();
//        new Thread(() -> printer.printer('B',1)).start();
//        new Thread(() -> printer.printer('C',2)).start();

        Thread tA = new Thread(new Printer(0, 'A'));
        Thread tB = new Thread(new Printer(1, 'B'));
        Thread tC = new Thread(new Printer(2, 'C'));

        tA.start();
        tB.start();
        tC.start();

    }

    private static final Object lock = new Object();
    private volatile static int state = 0;
    private static final int REPEAT = 5;

    static class Printer implements Runnable{

        private final int id;
        private final char ch;

        public Printer(int id, char ch){
            this.id = id;
            this.ch = ch;
        }
        @Override
        public void run() {

            for(int i = 0; i < REPEAT; i++){
                synchronized (lock){
                    while (state % 3 != id){
                        try{
                            lock.wait();
                        }catch (Exception e){
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print(ch + " ");
                    state++;
                    lock.notifyAll();
                }
            }

        }
    }
}

class ABCPrinter{

    int state = 0;
    private final int times;
    private final Lock lock = new ReentrantLock();
    private final Condition[] conditions = new Condition[3];

    public ABCPrinter(int times){
        this.times = times;
        for(int i = 0; i < 3; i++){
            conditions[i] = lock.newCondition();
        }
    }

    public void printer(char ch, int id){
        lock.lock();
        try{
            for(int i = 0; i < times; i++){
                while (state % 3 != id){
                    conditions[id].await();
                }
                System.out.print(ch);
                state++;
                conditions[(id+1) % 3].signal();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }

    }
}
