package low_level_design_patterns.logger.strategy.appender;

import low_level_design_patterns.logger.entity.LogMessage;

public interface Appender {
    void append(LogMessage message);
}
