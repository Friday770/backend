package com.laboratory.business.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import java.util.concurrent.ThreadPoolExecutor;

/**
 * 定时任务配置
 */
@Configuration
@EnableScheduling
public class SchedulerConfig {

    /**
     * 定时任务线程池
     *
     * @return
     */
    @Bean(name = "threadPoolTaskScheduler")
    public ThreadPoolTaskScheduler threadPoolTaskScheduler() {
        ThreadPoolTaskScheduler threadPoolTaskScheduler = new ThreadPoolTaskScheduler();
        threadPoolTaskScheduler.setPoolSize(4); // 线程池大小
        threadPoolTaskScheduler.setThreadNamePrefix("Scheduled-"); // 线程池线程名称前缀
        threadPoolTaskScheduler.setWaitForTasksToCompleteOnShutdown(true); // 线程池是否等待任务执行完成再关闭
        threadPoolTaskScheduler.setAwaitTerminationSeconds(60); // 线程池等待任务执行完成时间
        threadPoolTaskScheduler.setErrorHandler(Throwable::printStackTrace); // 线程池异常处理
        threadPoolTaskScheduler.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy()); // 线程池拒绝策略
        return threadPoolTaskScheduler;
    }

}
