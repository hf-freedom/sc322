package com.minesafety.task;

import com.minesafety.service.InspectionTaskService;
import com.minesafety.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledTasks {

    @Autowired
    private InspectionTaskService inspectionTaskService;

    @Autowired
    private StatisticsService statisticsService;

    @Scheduled(fixedRate = 60000)
    public void checkTimeoutTasks() {
        inspectionTaskService.checkAndEscalateTimeoutTasks();
    }

    @Scheduled(cron = "0 0 * * * ?")
    public void hourlyStatistics() {
        statisticsService.generateStatistics();
    }

    @Scheduled(cron = "0 0 8 * * ?")
    public void dailyMorningReport() {
        statisticsService.generateStatistics();
    }
}
