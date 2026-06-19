package java_8_problems;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumersPractices {

    public static void main(String[] args) {

        Consumer<String> c1 = System.out::println;

        c1.accept("hello");

        Consumer<List<Integer>> integer = list -> {
            for(int i : list){
                System.out.println(i + 100);
            }
        };

        Consumer<List<Integer>> integer2 = list ->{
            for(int i : list){
                System.out.println(i);
            }
        };

        integer.andThen(integer2).accept(Arrays.asList(1,2,3,4,5));

    }
}
