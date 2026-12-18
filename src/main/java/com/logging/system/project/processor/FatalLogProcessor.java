package com.logging.system.project.processor;

import com.logging.system.project.models.LogLevel;

public class FatalLogProcessor extends LogProcessor {
    public FatalLogProcessor(LogLevel level){
        super(level);
    }
}
