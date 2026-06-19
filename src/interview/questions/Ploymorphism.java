package interview.questions;

public class Ploymorphism {
    public static void main(String[] args) {
        new B();
    }
}

/*
        Constructor init happens first then
        field variable happens after the constructor is init.

 */


class A {

    A() {
        print();
    }

    void print() {
        System.out.println("A");
    }
}

class B extends A {

    int x = 100;

    void print() {
        System.out.println(x);
    }
}
