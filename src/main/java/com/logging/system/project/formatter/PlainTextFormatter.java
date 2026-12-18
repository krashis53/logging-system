package com.logging.system.project.formatter;

import com.logging.system.project.models.LogMessage;

public class PlainTextFormatter implements LogFormatter {
    @Override
    public String format(LogMessage message) {
        return String.format("[%d] [%s] [%s] - [%s]", message.getTimestamp(), message.getLevel(), message.getThreadName(), message.getMessage());
    }
}
