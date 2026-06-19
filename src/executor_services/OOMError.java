package executor_services;

public class OOMError {
    public static void main(String[] args) {

        for(int i = 0; i < Integer.MAX_VALUE; i++){
            new Thread(() -> {
                System.out.println(Thread.currentThread().getName() + " index is : ");
            }).start();
        }

    }
}
