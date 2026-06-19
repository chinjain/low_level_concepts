package low_level_design_patterns.logger.strategy.appender;

import low_level_design_patterns.logger.entity.LogMessage;
import low_level_design_patterns.logger.strategy.formatter.LogFormatter;

import java.io.FileWriter;
import java.io.IOException;

public class FileAppender implements  Appender{

    private LogFormatter logFormatter;
    private String filePath;
    private FileWriter fileWriter;

    public FileAppender(
            LogFormatter formatter,
            String filePath) {
        this.logFormatter = formatter;
        this.filePath = filePath;

        try{
            this.fileWriter = new FileWriter(filePath,true);
        } catch (IOException e){
            throw new RuntimeException(
                    "File: "
                            + filePath, e);
        }
    }

    @Override
    public void append(LogMessage message) {
        try{
            fileWriter.write(logFormatter.format(message) + "/n");
            fileWriter.flush();
        } catch (Exception e){
            System.err.println(
                    "Log write failed: "
                            + e.getMessage());
        }
    }
}
