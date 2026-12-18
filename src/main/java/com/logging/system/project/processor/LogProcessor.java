package com.logging.system.project.processor;

import com.logging.system.project.appender.LogAppender;
import com.logging.system.project.models.LogLevel;
import com.logging.system.project.models.LogMessage;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class LogProcessor {
    protected LogProcessor nextProcessor;
    protected final LogLevel level;
    protected final List<LogAppender> logAppenders = new CopyOnWriteArrayList<>();

    protected LogProcessor(LogLevel level){
        this.level= level;
    }

    public LogProcessor setNextProcessor(LogProcessor nextProcessor){
        this.nextProcessor= nextProcessor;
        return nextProcessor;
    }

    public void addAppender(LogAppender appender){
        logAppenders.add(appender);
    }

    protected void write(LogMessage message) {
        for(LogAppender logAppender : logAppenders) {
            logAppender.append(message);
        }
    }

    protected boolean canHandle(LogLevel level){
        return this.level == level;
    }

    public void process(LogMessage message){
        if(canHandle(message.getLevel())){
            write(message);
        } else {
            if(Objects.nonNull(nextProcessor)) {
                nextProcessor.process(message);
            }
        }
    }
}
