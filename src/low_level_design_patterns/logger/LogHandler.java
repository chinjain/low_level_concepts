package low_level_design_patterns.logger;

import low_level_design_patterns.logger.entity.LogMessage;

public abstract class LogHandler {

    private LogHandler nextHandler;

    public LogHandler setNextHandler(LogHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public abstract void handle(LogMessage message);

    protected void passToNext(LogMessage message){
        if(nextHandler != null){
            nextHandler.handle(message);
        }
    }
}
