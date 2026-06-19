package low_level_design_patterns.rateLimiter.strategy;

public interface RateLimitStrategy {
    boolean allowRequest(String userId);
}
