package com.logging.system.project.logger;

import com.logging.system.project.appender.ConsoleAppender;
import com.logging.system.project.appender.LogAppender;
import com.logging.system.project.config.LoggerConfig;
import com.logging.system.project.formatter.LogFormatter;
import com.logging.system.project.formatter.PlainTextFormatter;
import com.logging.system.project.models.LogLevel;
import com.logging.system.project.models.LogMessage;
import com.logging.system.project.processor.*;

import java.util.function.Supplier;

public class Logger {
    private static volatile Logger instance;
    private volatile LogLevel minLevel;
    private volatile LogProcessor chainHead;

    private Logger(LoggerConfig config){
        /*
        LogFormatter logFormatter = new PlainTextFormatter();
        LogAppender consoleAppender = new ConsoleAppender(logFormatter);
        LogAppender fileAppender = new FileAppender("application.log", logFormatter);

        LogProcessor debug = new DebugLogProcessor(LogLevel.DEBUG);
        LogProcessor info = new InfoLogProcessor(LogLevel.INFO);
        LogProcessor warn = new WarnLogProcessor(LogLevel.WARN);
        LogProcessor error = new ErrorLogProcessor(LogLevel.ERROR);
        LogProcessor fatal = new FatalLogProcessor(LogLevel.FATAL);

        debug.addAppender(consoleAppender);
        info.addAppender(consoleAppender);
        warn.addAppender(consoleAppender);
        error.addAppender(consoleAppender);
        error.addAppender(fileAppender);
        fatal.addAppender(consoleAppender);
        fatal.addAppender(fileAppender);

        debug.setNextProcessor(info)
                .setNextProcessor(warn)
                .setNextProcessor(error)
                .setNextProcessor(fatal);

        this.chainHead = debug;
         */

        applyConfig(config);
    }

    public void setMinLevel(LogLevel level){
        this.minLevel = level;
    }

    public void log(LogLevel logLevel, String message){
        if(logLevel.getSeverity() < minLevel.getSeverity()){
            return;
        }
        chainHead.process(new LogMessage(logLevel, message));
    }

    public static Logger getInstance(){
        if(instance == null){
            synchronized(Logger.class) {
                if(instance == null){
                    instance = new Logger(defaultConfig());
                }
            }
        }

        return instance;
    }

    /**
     * Call at application startup (or later to swap config at runtime)
     */
    public synchronized void configure(LoggerConfig config) {
        if(config== null){
            throw new IllegalArgumentException("LoggerConfig cannot be null");
        }
        applyConfig(config);
    }

    public void applyConfig(LoggerConfig config) {
        this.minLevel= config.getMinLevel();
        this.chainHead= buildChain(config);
    }

    private LogProcessor buildChain(LoggerConfig config) {
        LogProcessor debug= new DebugLogProcessor(LogLevel.DEBUG);
        LogProcessor info= new InfoLogProcessor(LogLevel.INFO);
        LogProcessor warn= new WarnLogProcessor(LogLevel.WARN);
        LogProcessor error= new ErrorLogProcessor(LogLevel.ERROR);
        LogProcessor fatal= new FatalLogProcessor(LogLevel.FATAL);

        attachAppenders(debug, LogLevel.DEBUG, config);
        attachAppenders(info, LogLevel.INFO, config);
        attachAppenders(warn, LogLevel.WARN, config);
        attachAppenders(error, LogLevel.ERROR, config);
        attachAppenders(fatal, LogLevel.FATAL, config);

        debug.setNextProcessor(info)
                .setNextProcessor(warn)
                .setNextProcessor(error)
                .setNextProcessor(fatal);

        return debug;
    }

    private void attachAppenders(LogProcessor processor, LogLevel level, LoggerConfig config) {
        for(LogAppender appender : config.getAppendersFor(level)) {
            processor.addAppender(appender);
        }
    }

    private static LoggerConfig defaultConfig() {
        LogFormatter formatter = new PlainTextFormatter();
        return new LoggerConfig.Builder()
                .minLevel(LogLevel.INFO)
                .addAppenderFromLevel(LogLevel.INFO, new ConsoleAppender(formatter))
                .build();
    }

    public void log(LogLevel level, Supplier<String> messageSupplier) {
        if(level.getSeverity() < minLevel.getSeverity()){
            return;
        }
        chainHead.process(new LogMessage(level, messageSupplier.get()));
    }

    public void debug(String message){
        log(LogLevel.DEBUG, message);
    }

    public void info(String message){
        log(LogLevel.INFO, message);
    }

    public void warn(String message){
        log(LogLevel.WARN, message);
    }

    public void error(String message){
        log(LogLevel.ERROR, message);
    }

    public void fatal(String message){
        log(LogLevel.FATAL, message);
    }
}
