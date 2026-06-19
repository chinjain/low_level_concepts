package java_8_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionsPractices {


    public static void main(String[] args) {

        Function<String,Integer> function =  new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s.length();
            }
        };
        Function<String, String> f2 = s -> s.substring(0,3);
        Function<List<Student>, List<Student>> startWithVip = li -> {
            List<Student> result = new ArrayList<>();
            for(Student s : li){
                if(f2.apply(s.getName()).equalsIgnoreCase("Vip")){
                    result.add(s);
                }
            }
            return result;
        };

        Student s1 = new Student("Vipul",21);
        Student s2 = new Student("Vipparan",21);
        Student s3 = new Student("arbjs",21);
        Student s4 = new Student("cjin",21);

        List<Student> students = Arrays.asList(s1,s2,s3,s4);
        startWithVip.apply(students).forEach(stud -> System.out.println(stud.getName()));


        System.out.println(function.apply("hieosfkjnsjkdfnjdnfs"));


        /*

        Function Chaining

         */

        Function<String, String> f3 = String::toUpperCase;
        Function<String, String> f4 = s -> s.substring(0,3);

        Function<String,String> funcOfFunc = f3.andThen(f4);

        System.out.println(s1.add(10,10));

        System.out.println("Chain " + funcOfFunc.apply("chinma "));

    }

    static class Student implements A,B{
        private String name;
        private int age;

//        @Override
//        public int add(int a,int b){
//            return A.super.add(10,2);
//        }

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }
    }
}

interface A{
    default int add(int a, int b){
        return a+b;
    }
}

interface B{

}
