package core_java;

public class InheritanceProblem {
    public static void main(String[] args) {
         new B();
    }
}


class A{
    int x = 0;

    A(){
        System.out.println("A -- Constructor");
    }

    public void work(){
        System.out.println("work");
    }
}

class B extends A {
    int x = 1;

    B(){
        System.out.println("B Constructor");
    }
    public void work(){
        System.out.println("Hey");
    }
}