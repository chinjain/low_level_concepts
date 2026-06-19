package low_level_design_patterns.rateLimiter;

import low_level_design_patterns.rateLimiter.service.RateLimiterService;
import low_level_design_patterns.rateLimiter.strategy.TokenBucketStrategy;

public class RateLimiterDemo {

    public static void main(String[] args) throws InterruptedException {
        RateLimiterService limiter = RateLimiterService.getInstance(new TokenBucketStrategy(5,2.0));
        System.out.println(
                "\n═══ Token Bucket ═══");
        System.out.println(
                "Capacity: 5 | Refill: 2/sec");

        String userId = "U001";

        for (int i = 1; i <= 10; i++) {
            limiter.allowRequest(userId);
        }

        limiter.allowRequest(userId);

        System.out.println(
                "\n⏳ Waiting 1 second...");
        Thread.sleep(1000);

        // 2 more requests — allowed
        limiter.allowRequest(userId);
        limiter.allowRequest(userId);

        // 3rd after refill — blocked
        limiter.allowRequest(userId);



    }
}
