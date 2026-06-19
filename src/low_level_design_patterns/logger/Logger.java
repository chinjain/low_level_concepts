package low_level_design_patterns.logger;

import low_level_design_patterns.logger.entity.LogMessage;
import low_level_design_patterns.logger.enums.LogLevel;
import low_level_design_patterns.logger.strategy.appender.Appender;
import low_level_design_patterns.logger.strategy.formatter.LogFormatter;

import java.util.ArrayList;
import java.util.List;


public class Logger {

    private String name;
    private LogLevel level;
    private List<Appender> appenders;
    private Logger parent;

    public Logger(String name) {
        this.name      = name;
        this.level     = LogLevel.DEBUG;
        this.appenders = new ArrayList<>();
    }

    private void log(LogLevel level, String message){
        if (level.ordinal()
                < this.level.ordinal()) {
            return;
        }

        LogMessage logMessage =
                new LogMessage(level, message);

        for (Appender appender : appenders) {
            appender.append(logMessage);
        }
    }

    public void debug(String msg) { log(LogLevel.DEBUG, msg); }
    public void info(String msg)  { log(LogLevel.INFO,  msg); }
    public void warn(String msg)  { log(LogLevel.WARN,  msg); }
    public void error(String msg) { log(LogLevel.ERROR, msg); }
    public void fatal(String msg) { log(LogLevel.FATAL, msg); }

    public void addAppender(Appender a)  { appenders.add(a); }
    public void setLevel(LogLevel level)    { this.level = level; }
    public void setParent(Logger parent)    { this.parent = parent; }
    public String getName()                 { return name; }
}
