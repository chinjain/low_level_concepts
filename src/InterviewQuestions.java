public class InterviewQuestions {

    public static void main(String[] args) {
        X x = new Y();
        System.out.println(x.x);
    }
}


class X{
    int x = 10;
}

class Y extends X{
    int x = 20;
}
