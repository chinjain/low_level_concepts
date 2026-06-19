package low_level_design_patterns.rateLimiter.strategy;

import low_level_design_patterns.rateLimiter.model.TokenBucket;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketStrategy implements RateLimitStrategy{

    private Map<String, TokenBucket> buckets = new ConcurrentHashMap<>();
    private final int capacity;
    private final double refillRate;

    public TokenBucketStrategy(int capacity, double refillRate){
        this.capacity = capacity;
        this.refillRate = refillRate;
    }


    @Override
    public boolean allowRequest(String userId) {
        buckets.putIfAbsent(userId, new TokenBucket(capacity,refillRate));

        return buckets.get(userId).tryConsume();
    }
}
