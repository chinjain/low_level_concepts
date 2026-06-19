package java_8_problems;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierPractices {

    public static void main(String[] args) {

        Predicate<Integer> p1 = x -> x % 2 == 0;
        Function<Integer, String> f1 = x -> x + " " + x;
        Consumer<String> consumer  = System.out::println;
        Supplier<Integer> integerSupplier = () -> 100;

        if(p1.test(integerSupplier.get())){
            consumer.accept(f1.apply(integerSupplier.get()));
        }

    }
}
