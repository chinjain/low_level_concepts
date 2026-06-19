package low_level_design_patterns.logger.strategy.formatter;

import low_level_design_patterns.logger.entity.LogMessage;

public class JsonFormatter implements LogFormatter{

    @Override
    public String format(LogMessage message) {
        return String.format(
                "{\"timestamp\":\"%s\"," +
                        "\"level\":\"%s\", " +
                        "\"thread\":\"%s\", "     +
                        "\"message\":\"%s\"}",
                message.getTimestamp(),
                message.getLevel(),
                message.getThreadName(),
                message.getMessage());
    }
}
