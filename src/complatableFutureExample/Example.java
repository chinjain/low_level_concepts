package complatableFutureExample;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static java.lang.Thread.sleep;

public class Example {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> {
            try {
                sleep(2000);
                return Thread.currentThread().getName() + "User: Chinmay";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        CompletableFuture<String> orderFuture = CompletableFuture.supplyAsync(() -> {
            try {
                sleep(2000);
                return "Orders: [Order1, Order2]";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        CompletableFuture<String> combineFuture = userFuture.thenCombineAsync(orderFuture, (user, order) ->{
           return user + " " + order;
        });

        System.out.println(combineFuture.get());

    }
}
