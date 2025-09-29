package com.laboratory.business.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.SimpleApplicationEventMulticaster;

import java.util.concurrent.Executor;

/**
 * 异步事件发布配置
 */
@Slf4j
@Configuration
public class EventConfig {

    /**
     * 异步事件广播器
     *
     * @param executor
     * @return
     */
    @Bean("applicationEventMulticaster")
    public SimpleApplicationEventMulticaster applicationEventMulticaster(@Qualifier("eventExecutor") Executor executor) {
        SimpleApplicationEventMulticaster eventMulticaster = new SimpleApplicationEventMulticaster();
        eventMulticaster.setTaskExecutor(executor);
        eventMulticaster.setErrorHandler(errorHandler -> log.error("Error while executing event", errorHandler));
        return eventMulticaster;
    }

}
