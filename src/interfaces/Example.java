package interfaces;

public class Example implements A,B{

    @Override
    public void show() {
        System.out.println("Example.show");
        B.super.show();
    }

    public static void main(String[] args) {
        B  example = new Example();
        example.show();

    }


}


interface A{
    void show();
}

interface B{
    default void show(){
        System.out.println("B");
        test();
    }

    private void test(){
        System.out.println("Calling test internally");
    }
}
