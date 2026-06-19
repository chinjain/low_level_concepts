package java_8_problems;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class BI_FunctionsPractices {

    public static void main(String[] args) {
        BiPredicate<Integer,Integer> biPredicate = (x,y ) -> x % 2 == 0 || y % 2 == 0;

        System.out.println(biPredicate.test(2,3));

        BiFunction<String,String,Integer> function = (x,y)-> x.length() + y.length();

        System.out.println(function.apply("ch","jsdnkfb"));


        BiConsumer<String, Integer> consumer = (x , y) -> {
            System.out.println(x.length() + y);
        };
        consumer.accept("chinmay",100);
    }
}
