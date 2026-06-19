package complatableFutureExample;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class ExceptionHandlingInCompletableFuture {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            if(true)
                throw new RuntimeException("Exception occured");

            return "success";
        }).handle((result, exception) -> {
            if(exception != null){
                System.out.println(exception.getLocalizedMessage());
                return "Handle exception gracefully";
            }

            return result;
        });

        System.out.println(future.get());

    }
}
