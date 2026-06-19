package java_8_problems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MaxRepeatingCharInString {

    public static void main(String[] args) {
        String s = "aabbbbbbbbcbakjasaslkdaaa";

         char output = s.chars().mapToObj( c ->(char)c)
                 .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                 .entrySet().stream().max(Map.Entry.comparingByValue())
                 .map(Map.Entry::getKey).get();

        System.out.println(output);

        if(s instanceof Object a){

        }

        //Generics Example
        Response<List<? extends Object>> response = new Response<>(Arrays.asList("chinmay","Jain"));
        System.out.println(response.getData());
    }
}

class Response<T>{

    protected T data;


    public Response(T data) {
        this.data = data;
    }


    public T getData(){
        return this.data;
    }

}
