package oops.constructor;

public class SuperConcepts {

    public static void main(String[] args) {
        int x = 20;
        B b = new B();
        C c = () -> {
            System.out.println(x); /*
             point to remember all the variable used in lambda must be final
             if the variable x is used in lambda function, then it will not allowed us to re-assign the same with
             new value.
             */
        };

//        x = 30;

        c.a();

    }
}


class A {
    A(String s){
        System.out.println(s);
    }
}


class B extends A{

    B(){
        super("abc");
        System.out.println("B");
    }
}


@FunctionalInterface
interface p{
    void a();
}

@FunctionalInterface
interface C extends p{
}