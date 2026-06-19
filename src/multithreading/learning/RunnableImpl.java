package multithreading.learning;

public class RunnableImpl implements Runnable{
    @Override
    public void run() {
        System.out.println("Runnable is working "+ Thread.currentThread().getName());
    }

    public static void main(String[] args) throws InterruptedException {
        RunnableImpl runnable = new RunnableImpl();
        Thread t1  = new Thread(runnable);

        System.out.println(Thread.currentThread().getName());
        t1.start();
        System.out.println("Main thread is dead :" + Thread.currentThread().getName());
    }
}
