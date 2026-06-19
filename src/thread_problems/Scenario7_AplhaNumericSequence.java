package thread_problems;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Scenario7_AplhaNumericSequence {

    private static final int LIMIT = 26; // Total letters and numbers to print in sequence
    private static final Object monitor = new Object(); // Shared lock object for synchronization
    private static volatile boolean isLetter = false; //

    public static void main(String[] args) {

//        Thread letterThread = new Thread(() -> {
//
//            for(char ch = 'A'; ch < 'A' + LIMIT; ch++){
//                synchronized (monitor){
//                    while (isLetter){
//                        try {
//                            monitor.wait();
//                        } catch (InterruptedException e) {
//                            throw new RuntimeException(e);
//                        }
//                    }
//                    System.out.println(ch + " ");
//                    isLetter = true;
//                    monitor.notify();
//                }
//            }
//
//        },"LETTER_THREAD");
//
//        Thread numberThread = new Thread(() -> {
//            for(int i = 1; i <= 26; i++){
//                synchronized (monitor){
//                     while (!isLetter){
//                        try {
//                            monitor.wait();
//                        } catch (InterruptedException e) {
//                            throw new RuntimeException(e);
//                        }
//                    }
//                }
//                System.out.println(i + " ");
//                monitor.notify();
//            }
//        }, "NUMBER_THREAD");
//
//
//        letterThread.start();
//        numberThread.start();

        ThreadPrinter t = new ThreadPrinter();

        Thread number = new Thread(t::printNumber,"NUMBER_THREAD");
        Thread letter = new Thread(t::printLetter,"LETTER_THREAD");

        number.start();
        letter.start();



    }
}


class ThreadPrinter{

    int state = 0;
    private final Lock lock = new ReentrantLock();
    private final Condition letterCondition = lock.newCondition();
    private final Condition numberCondition = lock.newCondition();

    public void printLetter(){
        lock.lock();

        try{
            for(char ch = 'A'; ch <= 'Z'; ch++){
                while (state != 0){
                    letterCondition.await();
                }
                System.out.println(Thread.currentThread().getName() + " " + ch);
                state = 1;
                numberCondition.signal();
            }

        } catch (Exception e){

        } finally {
            lock.unlock();
        }
    }

    public void printNumber(){
        lock.lock();
        try {
            for (int i = 1; i <= 26; i++) {
                while (state != 1) {
                    numberCondition.await();
                }
                System.out.print(Thread.currentThread().getName() + " " + i);
                state = 0;
                letterCondition.signal();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

}