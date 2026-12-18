package com.logging.system.project.logger;

import com.logging.system.project.appender.ConsoleAppender;
import com.logging.system.project.appender.FileAppender;
import com.logging.system.project.appender.LogAppender;
import com.logging.system.project.formatter.LogFormatter;
import com.logging.system.project.formatter.PlainTextFormatter;
import com.logging.system.project.models.LogLevel;
import com.logging.system.project.models.LogMessage;
import com.logging.system.project.processor.*;

public class Logger {
    private static volatile Logger instance;
    private volatile LogLevel minLevel;
    private final LogProcessor chainHead;

    private Logger(){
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
                    instance = new Logger();
                }
            }
        }

        return instance;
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
