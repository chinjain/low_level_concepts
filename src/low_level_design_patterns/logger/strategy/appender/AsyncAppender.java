package low_level_design_patterns.logger.strategy.appender;

import low_level_design_patterns.logger.entity.LogMessage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;


/*
Q1. Decorator kyun hai ye?
    → LogAppender implement karta hai ✅
    → Andar ek aur LogAppender wrap karta hai ✅
    → Logger ko nahi pata async hai ya nahi
    → Bas append() call karta hai

    AsyncAppender(FileAppender)  → async file
    AsyncAppender(ConsoleAppender) → async console
    Koi bhi appender async ban sakta hai ✅
 */

public class AsyncAppender implements Appender{

    private final BlockingQueue<LogMessage> queue;
    private final Thread workerThread;
    private Appender wrappedAppender;

    public AsyncAppender(
            Appender wrappedAppender) {
        this.wrappedAppender = wrappedAppender;
        this.queue = new LinkedBlockingQueue<>(50);
        this.workerThread = new Thread(() -> {
            while (true) {
                try {
                    LogMessage message = queue.take();
                    wrappedAppender.append(message);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

        });
        this.workerThread.setDaemon(true);
        this.workerThread.start();
    }

    @Override
    public void append(LogMessage message) {
        queue.offer(message);
    }
}
