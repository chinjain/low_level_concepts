package low_level_design_patterns.rateLimiter.model;

public class TokenBucket {

    private final int capacity;
    private double tokens;
    private final double refillrate;
    private long lastRefillTime;

    public TokenBucket(int capacity, double refillrate){
        this.capacity = capacity;
        this.refillrate = refillrate;
        this.lastRefillTime = System.currentTimeMillis();
        this.tokens = capacity;
    }

    private void refill(){
        long now = System.currentTimeMillis();
        long elapsed = now - lastRefillTime;

        double tokensToAdd = (elapsed / 1000) * refillrate;
        tokens = Math.min(capacity, tokensToAdd + tokens);

        lastRefillTime = now;
    }

    public synchronized boolean tryConsume(){
        refill();

        if(tokens >= 1){
            tokens--;
            return true;
        }
        return false;
    }

    public double getTokens() {
        return tokens;
    }
}
