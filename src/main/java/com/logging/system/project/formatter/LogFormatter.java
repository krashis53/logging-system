package com.logging.system.project.formatter;

import com.logging.system.project.models.LogMessage;

public interface LogFormatter {
    String format(LogMessage message);
}
