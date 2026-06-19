package low_level_design_patterns.logger;

import low_level_design_patterns.logger.enums.LogLevel;
import low_level_design_patterns.logger.strategy.appender.ConsoleAppender;
import low_level_design_patterns.logger.strategy.formatter.SimpleFormatter;

import java.util.HashMap;
import java.util.Map;

public class LogManager {

    private static volatile LogManager instance;
    private Map<String, Logger> loggers;
    private Logger rootLogger;

    private LogManager() {
        this.loggers  = new HashMap<>();
        this.rootLogger = new Logger("root");

        rootLogger.setLevel(LogLevel.DEBUG);
        rootLogger.addAppender(new ConsoleAppender(new SimpleFormatter()));
    }

    public static LogManager getInstance() {
        if (instance == null) {
            synchronized (LogManager.class) {
                if (instance == null) {
                    instance = new LogManager();
                }
            }
        }
        return instance;
    }

    public Logger getLogger(String name) {
        // Already exists? Same return karo
        if (loggers.containsKey(name)) {
            return loggers.get(name);
        }

        // Naya Logger banao
        Logger logger = new Logger(name);

        // Parent set karo
        Logger parent = getParentLogger(name);
        logger.setParent(parent);

        // Register karo
        loggers.put(name, logger);
        return logger;
    }

    private Logger getParentLogger(String name) {
        int lastDot = name.lastIndexOf(".");

        if (lastDot == -1) {
            // No dot → parent is root
            return rootLogger;
        }

        // Parent name nikalo
        String parentName =
                name.substring(0, lastDot);

        // Parent logger lo (recursively)
        return getLogger(parentName);
    }

    public Logger getRootLogger() {
        return rootLogger;
    }
}
