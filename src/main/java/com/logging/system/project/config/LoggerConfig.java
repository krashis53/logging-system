package com.logging.system.project.config;

import com.logging.system.project.appender.LogAppender;
import com.logging.system.project.models.LogLevel;

import java.util.*;

public class LoggerConfig {
    private final LogLevel minLevel;
    private final Map<LogLevel, List<LogAppender>> appendersByLevel;

    private LoggerConfig(Builder builder) {
        this.minLevel = builder.minLevel;

        Map<LogLevel, List<LogAppender>> copy = new EnumMap<>(LogLevel.class);
        for(Map.Entry<LogLevel, List<LogAppender>> entry : builder.appendersByLevel.entrySet()){
            copy.put(entry.getKey(), Collections.unmodifiableList(new ArrayList(entry.getValue())));
        }
        this.appendersByLevel = Collections.unmodifiableMap(copy);
    }

    public LogLevel getMinLevel() {
        return minLevel;
    }

    public List<LogAppender> getAppendersFor(LogLevel level){
        return appendersByLevel.getOrDefault(level, Collections.emptyList());
    }

    public static class Builder {
        private LogLevel minLevel;
        private final Map<LogLevel, List<LogAppender>> appendersByLevel = new EnumMap<>(LogLevel.class);

        public Builder minLevel(LogLevel minLevel) {
            if(minLevel == null) {
                throw new IllegalArgumentException("minLevel cannot be null");
            }
            this.minLevel = minLevel;
            return this;
        }

        public Builder addAppender(LogLevel level, LogAppender logAppender) {
            if(level == null || logAppender == null){
                throw new IllegalArgumentException("level and logAppender cannot be null");
            }
            this.appendersByLevel
                    .computeIfAbsent(level, k -> new ArrayList<>())
                    .add(logAppender);

            return this;
        }

        /**
         * Convenience method to add one appender to every level at or above minLevel
         */
        public Builder addAppenderFromLevel(LogLevel startLevel, LogAppender logAppender) {
            if(startLevel == null || logAppender == null){
                throw new IllegalArgumentException("startLevel and logAppender cannot be null");
            }
            for(LogLevel level : LogLevel.values()){
                if(level.getSeverity() >= startLevel.getSeverity()){
                    addAppender(level, logAppender);
                }
            }

            return this;
        }

        public LoggerConfig build() {
            return new LoggerConfig(this);
        }
    }
}
