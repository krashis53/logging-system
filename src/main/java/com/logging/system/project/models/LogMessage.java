package com.logging.system.project.models;

public class LogMessage {
    private final LogLevel level;
    private final String message;
    private final long timestamp;
    private final String threadName;

    public LogMessage(LogLevel level, String message){
        this.level = level;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
        this.threadName = Thread.currentThread().getName();
    }

    public LogLevel getLevel() {
        return this.level;
    }

    public String getMessage() {
        return this.message;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getThreadName() {
        return this.threadName;
    }
}
