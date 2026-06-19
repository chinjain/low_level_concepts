package multithreading.learning;

public class MonitorLockExample {

    public static void main(String[] args) {

        MonitorLockExample ob1 = new MonitorLockExample();

        Thread t1 = new Thread(ob1::task1);
        Thread t2 = new Thread(ob1::task2);
        Thread t3 = new Thread(ob1::task3);

        t1.start();
        t2.start();
        t3.start();

    }

    public synchronized void task1(){
        try {
            System.out.println("task 1");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Task1 is working");
    }

    public void task2(){
        System.out.println("Task2 is working");
        synchronized (this){
            System.out.println("synchronized task2 inside");
        }
    }

    public void task3(){
        System.out.println("Task3 is working");
    }
}
