package java_8_problems;

import java.util.Arrays;
import java.util.List;

public class ListPrinter {

    public static void main(String[] args) {

        List<Integer> integers = Arrays.asList(1,2,3,4,5,6,7,8,5,4);
        List<String> strings = Arrays.asList("1","2","3","four","5");

        strings.stream().map(str -> {
            try{
                return Integer.parseInt(str);
            } catch (Exception e){
                return -1;
            }
        }).forEach(System.out::println);;


        /*
        This piece of code Stream will always run the code on each element then pick the other elemeent after the completetion
        of the full-code.
         */
        integers.stream().filter(
                x ->{
                    System.out.println("Filter : " + x);
                    return x > 2;
                }
        ).map(
                 x -> {
            System.out.println("Mapping : " + x);
            return x * 2;
        }).forEach(x -> System.out.println("Printing : " + x));

    }
}
