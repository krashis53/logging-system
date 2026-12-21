package com.logging.system.project;

import com.logging.system.project.appender.ConsoleAppender;
import com.logging.system.project.appender.FileAppender;
import com.logging.system.project.appender.LogAppender;
import com.logging.system.project.config.LoggerConfig;
import com.logging.system.project.formatter.LogFormatter;
import com.logging.system.project.formatter.PlainTextFormatter;
import com.logging.system.project.logger.Logger;
import com.logging.system.project.models.LogLevel;

public class Main {
    public static void main(String[] args){
        /*
        Logger logger = Logger.getInstance();

        logger.setMinLevel(LogLevel.DEBUG);

        logger.debug("This is a debug message");
        logger.info("This is an info message");
        logger.warn("This is a warn message");
        logger.error("This is an error message");
        logger.fatal("This is a fatal message");

        logger.setMinLevel(LogLevel.WARN);
        System.out.println("Changed minimum log level to WARN");

        logger.debug("This will be ignored");
        logger.warn("This is not ignored");
        */

        LogFormatter logFormatter= new PlainTextFormatter();
        LogAppender consoleAppender= new ConsoleAppender(logFormatter);
        LogAppender fileAppender= new FileAppender("application.log", logFormatter);

        LoggerConfig config= new LoggerConfig.Builder()
                .minLevel(LogLevel.DEBUG)
                .addAppenderFromLevel(LogLevel.DEBUG, consoleAppender)
                .addAppenderFromLevel(LogLevel.ERROR, fileAppender)
                .build();

        Logger logger = Logger.getInstance();
        logger.configure(config);

        logger.debug("This is a debug message");
        logger.info("This is an info message");
        logger.warn("This is a warn message");
        logger.error("This is an error message");
        logger.fatal("This is a fatal message");
    }
}
