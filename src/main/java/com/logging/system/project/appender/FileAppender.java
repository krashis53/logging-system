package com.logging.system.project.appender;

import com.logging.system.project.formatter.LogFormatter;
import com.logging.system.project.models.LogMessage;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileAppender implements LogAppender {
    private final String filePath;
    private final LogFormatter formatter;

    public FileAppender(String filePath, LogFormatter formatter){
        this.filePath= filePath;
        this.formatter= formatter;
    }

    @Override
    public synchronized void append(LogMessage message){
        try (PrintWriter writer= new PrintWriter(new FileWriter(filePath, true))) {
            writer.println(formatter.format(message));
        } catch (IOException e){
            System.err.println("Failed to write log to file: " + e.getMessage());
        }
    }
}
