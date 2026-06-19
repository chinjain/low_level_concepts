package interfaces;

public class CustomFunctionalInterface {

    public static void main(String[] args) {
        Calculate add = Integer::sum;

        System.out.println(add.calculate(10,20));
    }
}

@FunctionalInterface
interface Calculate{
    int calculate(int a, int b);
}
