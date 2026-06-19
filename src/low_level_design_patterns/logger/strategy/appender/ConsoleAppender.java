package low_level_design_patterns.logger.strategy.appender;

import low_level_design_patterns.logger.entity.LogMessage;
import low_level_design_patterns.logger.strategy.formatter.LogFormatter;

public class ConsoleAppender implements Appender{

    private LogFormatter formatter;

    public ConsoleAppender(LogFormatter logFormatter){
        this.formatter = logFormatter;
    }

    @Override
    public synchronized void append(LogMessage message) {
        System.out.println(formatter.format(message));
    }
}
