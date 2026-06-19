
public class BasicCircuitBreaker {

    private int failureCount = 0;
    private final int failureThreshold;

    public BasicCircuitBreaker(int failureThreshold) {
        this.failureThreshold = failureThreshold;
    }

    public static void main(String[] args) {

    }
}
