package multithreading.learning;

import java.util.concurrent.locks.ReentrantLock;

public class ReetrantLockExamplet {
    public static void main(String[] args) {

        ReentrantLock lock = new ReentrantLock();
        Resources r1 = new Resources();
        Resources r2 = new Resources();

        Thread t1 = new Thread(()->{
            for(int i = 0; i < 5; i++){
                r1.producer(lock);
            }
        } );
        Thread t2 = new Thread(()-> r1.producer(lock));

        t1.start();
        t2.start();

    }
}

class Resources{

    boolean isAvailable = false;

    public void producer(ReentrantLock reentrantLock){

        try{

            reentrantLock.lock();
            System.out.println("Lock acquired by : " + Thread.currentThread().getName());
            Thread.sleep(1000);
            isAvailable = true;

        } catch (Exception e){

        } finally {
            reentrantLock.unlock();
            System.out.println("Lock release by : " + Thread.currentThread().getName());
        }
    }
}
