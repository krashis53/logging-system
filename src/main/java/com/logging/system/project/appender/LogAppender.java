package com.logging.system.project.appender;

import com.logging.system.project.models.LogMessage;

public interface LogAppender {
    void append(LogMessage message);
}
