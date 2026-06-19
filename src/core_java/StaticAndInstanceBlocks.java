package core_java;

public class StaticAndInstanceBlocks {



    int x = instanceInit();

    {
        System.out.println("instance block");
    }

    static {
        System.out.println("Static block");
    }

    private int instanceInit() {
        System.out.println("Instance Variable Initialization");
        return 10;
    }

    StaticAndInstanceBlocks(){
        System.out.println("Constructor");
    }



    int a;
    static String input  = "CHINMAY JAIN";

    public static void main(String[] args) {

        StaticAndInstanceBlocks ob1 = new StaticAndInstanceBlocks();
        StaticAndInstanceBlocks.input = "ABC";
        ob1.a = 10;

        StaticAndInstanceBlocks ob2 = new StaticAndInstanceBlocks();
        ob2.a = 20;

        System.out.println(ob1.a + " " + ob2.a);
        System.out.println(input);

    }
}
