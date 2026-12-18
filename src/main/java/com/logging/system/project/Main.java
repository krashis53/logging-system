package com.logging.system.project;

import com.logging.system.project.logger.Logger;
import com.logging.system.project.models.LogLevel;

public class Main {
    public static void main(String[] args){
        Logger logger = Logger.getInstance();

        logger.setMinLevel(LogLevel.DEBUG);

        logger.debug("This is a debug message");
        logger.info("This is an info message");
        logger.warn("This is a warn message");
        logger.error("This is an error message");
        logger.fatal("This is a fatal message");

        logger.setMinLevel(LogLevel.WARN);
        System.out.println("Changed minimum log level to WARN");

        logger.debug("This will be ignored");
        logger.warn("This is not ignored");
    }
}
