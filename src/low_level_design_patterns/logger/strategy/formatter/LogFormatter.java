package low_level_design_patterns.logger.strategy.formatter;

import low_level_design_patterns.logger.entity.LogMessage;

public interface LogFormatter {
    String format(LogMessage message);
}
