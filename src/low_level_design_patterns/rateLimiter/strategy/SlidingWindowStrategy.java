package low_level_design_patterns.rateLimiter.strategy;

import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowStrategy implements RateLimitStrategy{

    private Map<String, Queue<Long>> requestTimestamps = new ConcurrentHashMap<>();
    private final int maxRequests;
    private final long windowSizeMs;

    public SlidingWindowStrategy(int maxRequests, long windowSizeMs){
        this.maxRequests  = maxRequests;
        this.windowSizeMs = windowSizeMs;
    }

    @Override
    public boolean allowRequest(String userId) {
       long now = System.currentTimeMillis();
       requestTimestamps.putIfAbsent(userId, new LinkedList<>());

       Queue<Long> timeStamp = requestTimestamps.get(userId);

       while (!timeStamp.isEmpty() && now - timeStamp.peek() > windowSizeMs){
           timeStamp.poll();
       }

       if(timeStamp.size() < maxRequests){
           timeStamp.offer(now);
           return true;
       }

       return false;
    }
}
