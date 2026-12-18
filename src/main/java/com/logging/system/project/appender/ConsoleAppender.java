package com.logging.system.project.appender;

import com.logging.system.project.formatter.LogFormatter;
import com.logging.system.project.models.LogMessage;

public class ConsoleAppender implements LogAppender {
    private final LogFormatter formatter;

    public ConsoleAppender(LogFormatter formatter){
        this.formatter= formatter;
    }

    @Override
    public void append(LogMessage message){
        System.out.println(formatter.format(message));
    }
}
