package com.minesafety.service;

import com.minesafety.entity.*;
import com.minesafety.enums.*;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class StatisticsService {

    @Autowired
    private DataStorage dataStorage;

    public StatisticsData generateStatistics() {
        StatisticsData stats = new StatisticsData();
        stats.setStatisticsTime(new Date());

        List<Area> areas = dataStorage.getAreas().values().stream().collect(java.util.stream.Collectors.toList());
        stats.setHighRiskAreaCount((int) areas.stream()
                .filter(a -> a.getRiskLevel() == RiskLevel.HIGH || a.getRiskLevel() == RiskLevel.SEVERE)
                .count());
        stats.setLockedAreaCount((int) areas.stream()
                .filter(a -> a.getStatus() == AreaStatus.LOCKED)
                .count());
        stats.setSuspendedAreaCount((int) areas.stream()
                .filter(a -> a.getStatus() == AreaStatus.SUSPENDED)
                .count());

        List<HiddenDanger> dangers = dataStorage.getDangers().values().stream().collect(java.util.stream.Collectors.toList());
        stats.setUnrectifiedDangerCount((int) dangers.stream()
                .filter(d -> d.getStatus() != DangerStatus.CLOSED)
                .count());
        stats.setSevereDangerCount((int) dangers.stream()
                .filter(d -> d.getRiskLevel() == RiskLevel.SEVERE)
                .count());

        List<InspectionTask> tasks = dataStorage.getTasks().values().stream().collect(java.util.stream.Collectors.toList());
        stats.setTotalInspectionTaskCount(tasks.size());
        stats.setCompletedInspectionTaskCount((int) tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.COMPLETED)
                .count());
        stats.setPendingTaskCount((int) tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.PENDING || t.getStatus() == TaskStatus.ASSIGNED)
                .count());
        stats.setInProgressTaskCount((int) tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS)
                .count());
        stats.setTimeoutTaskCount((int) tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.TIMEOUT || t.getStatus() == TaskStatus.ESCALATED)
                .count());

        if (tasks.size() > 0) {
            stats.setInspectionCompletionRate((double) stats.getCompletedInspectionTaskCount() / tasks.size() * 100);
        } else {
            stats.setInspectionCompletionRate(0.0);
        }

        dataStorage.getStatisticsHistory().add(stats);
        return stats;
    }

    public StatisticsData getLatestStatistics() {
        if (dataStorage.getStatisticsHistory().isEmpty()) {
            return generateStatistics();
        }
        return dataStorage.getStatisticsHistory().get(dataStorage.getStatisticsHistory().size() - 1);
    }

    public List<StatisticsData> getStatisticsHistory() {
        return dataStorage.getStatisticsHistory();
    }
}
