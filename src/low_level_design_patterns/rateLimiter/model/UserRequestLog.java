package low_level_design_patterns.rateLimiter.model;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class UserRequestLog {
    private final String userId;
    private final Deque<Long> timestamps;

    public UserRequestLog(String userId){
        this.userId = userId;
        this.timestamps = new ArrayDeque<>();
    }

    public void addRequest() {
        timestamps.addLast(System.currentTimeMillis());
    }

    public void cleanExpired(long windowMs){
        long cutOff = System.currentTimeMillis() - windowMs;

        while (!timestamps.isEmpty() && timestamps.peekFirst() < windowMs){
            timestamps.pollFirst();
        }
    }

    public int getCount() {
        return timestamps.size();
    }

    public String getUserId() {
        return userId;
    }
}
