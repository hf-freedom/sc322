package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.StatisticsData;
import com.minesafety.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/latest")
    public Result<StatisticsData> getLatestStatistics() {
        return Result.success(statisticsService.getLatestStatistics());
    }

    @PostMapping("/generate")
    public Result<StatisticsData> generateStatistics() {
        return Result.success(statisticsService.generateStatistics());
    }

    @GetMapping("/history")
    public Result<List<StatisticsData>> getStatisticsHistory() {
        return Result.success(statisticsService.getStatisticsHistory());
    }
}
