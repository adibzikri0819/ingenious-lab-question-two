package com.example.scheduler;

import com.example.service.StockDataService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StockDataQuartzJob implements Job {

    @Autowired
    private StockDataService stockDataService;

    @Override
    public void execute(JobExecutionContext context) {
        System.out.println("Quartz Job running: fetchAndSaveDailyStockSummary...");
        stockDataService.fetchAndSaveDailyStockSummary();
    }
}

