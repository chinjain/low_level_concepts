package stamped_lock;

import java.util.concurrent.locks.StampedLock;

public class SharedResources {
    boolean isAvailable = false;
    int a = 10;

    StampedLock lock = new StampedLock();

    public void producer(){
        long stamp = lock.tryOptimisticRead();
        try{
            System.out.println("Read lock acquired by : " + Thread.currentThread().getName());
            isAvailable = true;
            a = 20;
//            Thread.sleep(1000);
            if(lock.validate(stamp)){
                System.out.println("Updated value is : " + a);
            }else{
                a = 10;
                System.out.println("Rollback of work :" + a);
            }
        } catch (Exception e){

        }
//        finally {
//            System.out.println("Read lock released by : " + Thread.currentThread().getName());
//        }
    }

    public void consumer(){
        long stamp = lock.writeLock();
        try{
            System.out.println("Write lock acquired by : " + Thread.currentThread().getName());
            isAvailable = false;
            a = 30;
        } finally {
            lock.unlockWrite(stamp);
            System.out.println("Write lock released by : " + Thread.currentThread().getName());
        }
    }
}
