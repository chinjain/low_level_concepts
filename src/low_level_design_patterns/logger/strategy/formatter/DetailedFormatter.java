package low_level_design_patterns.logger.strategy.formatter;

import low_level_design_patterns.logger.entity.LogMessage;

public class DetailedFormatter implements LogFormatter{


    @Override
    public String format(LogMessage message) {
        return String.format(
                "[%s] [%s] [%s] %s",
                message.getTimestamp(),
                message.getLevel(),
                message.getThreadName(),
                message.getMessage());
    }
}
