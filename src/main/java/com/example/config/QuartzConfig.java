package com.example.config;

import com.example.scheduler.StockDataQuartzJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail stockDataJobDetail() {
        return JobBuilder.newJob(StockDataQuartzJob.class)
                .withIdentity("stockDataJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger stockDataJobTrigger(JobDetail stockDataJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(stockDataJobDetail)
                .withIdentity("stockDataTrigger")

                .withSchedule(CronScheduleBuilder.cronSchedule("0 */1 * * * ?")
                        .inTimeZone(java.util.TimeZone.getTimeZone("Asia/Kuala_Lumpur")))
                .build();
    }
}
