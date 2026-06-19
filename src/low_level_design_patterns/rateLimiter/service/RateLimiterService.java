package low_level_design_patterns.rateLimiter.service;

import low_level_design_patterns.rateLimiter.strategy.RateLimitStrategy;

public class RateLimiterService {
    private static volatile RateLimiterService instance;
    private RateLimitStrategy strategy;

    private RateLimiterService(RateLimitStrategy strategy){
        this.strategy = strategy;
    }

    public static RateLimiterService getInstance(RateLimitStrategy strategy){
        if(instance == null){
            synchronized (RateLimiterService.class){
                if(instance == null)
                    instance = new RateLimiterService(strategy);
            }
        }

        return instance;
    }


    public boolean allowRequest(String userId){
        boolean allowed = strategy.allowRequest(userId);
        System.out.println(allowed ? "✅ ALLOWED: " + userId : "❌ BLOCKED: " + userId
                        + " → 429 Too Many Requests");

        return allowed;
    }

    public void setStrategy(RateLimitStrategy strategy) {
        this.strategy = strategy;
    }
}
