package low_level_design_patterns.logger;

import low_level_design_patterns.logger.enums.LogLevel;
import low_level_design_patterns.logger.strategy.appender.AsyncAppender;
import low_level_design_patterns.logger.strategy.appender.ConsoleAppender;
import low_level_design_patterns.logger.strategy.appender.FileAppender;
import low_level_design_patterns.logger.strategy.formatter.DetailedFormatter;
import low_level_design_patterns.logger.strategy.formatter.JsonFormatter;
import low_level_design_patterns.logger.strategy.formatter.SimpleFormatter;

public class LoggerMain {

    public static void main(String[] args) {
        LogManager manager = LogManager.getInstance();

        Logger rootLogger = manager.getRootLogger();
        rootLogger.setLevel(LogLevel.ERROR);
        rootLogger.addAppender(
                new FileAppender(new DetailedFormatter(), "app.log")
        );

        Logger paymentLogger =
                manager.getLogger(
                        "com.boutiqaat.payment");
        paymentLogger.setLevel(LogLevel.ERROR);
        paymentLogger.addAppender(
                new FileAppender(
                        new SimpleFormatter(),"app.log"));

        Logger orderLogger =
                manager.getLogger(
                        "com.boutique.order");
        orderLogger.setLevel(LogLevel.INFO);
        orderLogger.addAppender(
                new AsyncAppender(
                        new FileAppender(
                                new JsonFormatter(),"app.log")));


        System.out.println(
                "\n═══ Payment Logger ═══");
        paymentLogger.debug("DB query");

        paymentLogger.info("Payment init");
        // ❌ filtered — INFO < ERROR

        paymentLogger.error("Payment failed!");
        // ✅ Console mein → ERROR >= ERROR
        // ✅ File mein → chain → rootLogger

        System.out.println(
                "\n═══ Order Logger ═══");
        orderLogger.debug("Order query");
        // ❌ filtered — DEBUG < INFO

        orderLogger.info("Order placed");
        // ✅ Async Console → INFO >= INFO
        // ✅ File mein → chain → rootLogger

        orderLogger.warn("Stock low");
        // ✅ Async Console
        // ✅ File mein → chain

    }
}
