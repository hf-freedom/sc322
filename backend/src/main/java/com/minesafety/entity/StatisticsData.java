package com.minesafety.entity;

import java.util.Date;

public class StatisticsData {
    private Date statisticsTime;
    private Integer highRiskAreaCount;
    private Integer unrectifiedDangerCount;
    private Integer totalInspectionTaskCount;
    private Integer completedInspectionTaskCount;
    private Double inspectionCompletionRate;
    private Integer pendingTaskCount;
    private Integer inProgressTaskCount;
    private Integer timeoutTaskCount;
    private Integer severeDangerCount;
    private Integer lockedAreaCount;
    private Integer suspendedAreaCount;

    public Date getStatisticsTime() { return statisticsTime; }
    public void setStatisticsTime(Date statisticsTime) { this.statisticsTime = statisticsTime; }
    public Integer getHighRiskAreaCount() { return highRiskAreaCount; }
    public void setHighRiskAreaCount(Integer highRiskAreaCount) { this.highRiskAreaCount = highRiskAreaCount; }
    public Integer getUnrectifiedDangerCount() { return unrectifiedDangerCount; }
    public void setUnrectifiedDangerCount(Integer unrectifiedDangerCount) { this.unrectifiedDangerCount = unrectifiedDangerCount; }
    public Integer getTotalInspectionTaskCount() { return totalInspectionTaskCount; }
    public void setTotalInspectionTaskCount(Integer totalInspectionTaskCount) { this.totalInspectionTaskCount = totalInspectionTaskCount; }
    public Integer getCompletedInspectionTaskCount() { return completedInspectionTaskCount; }
    public void setCompletedInspectionTaskCount(Integer completedInspectionTaskCount) { this.completedInspectionTaskCount = completedInspectionTaskCount; }
    public Double getInspectionCompletionRate() { return inspectionCompletionRate; }
    public void setInspectionCompletionRate(Double inspectionCompletionRate) { this.inspectionCompletionRate = inspectionCompletionRate; }
    public Integer getPendingTaskCount() { return pendingTaskCount; }
    public void setPendingTaskCount(Integer pendingTaskCount) { this.pendingTaskCount = pendingTaskCount; }
    public Integer getInProgressTaskCount() { return inProgressTaskCount; }
    public void setInProgressTaskCount(Integer inProgressTaskCount) { this.inProgressTaskCount = inProgressTaskCount; }
    public Integer getTimeoutTaskCount() { return timeoutTaskCount; }
    public void setTimeoutTaskCount(Integer timeoutTaskCount) { this.timeoutTaskCount = timeoutTaskCount; }
    public Integer getSevereDangerCount() { return severeDangerCount; }
    public void setSevereDangerCount(Integer severeDangerCount) { this.severeDangerCount = severeDangerCount; }
    public Integer getLockedAreaCount() { return lockedAreaCount; }
    public void setLockedAreaCount(Integer lockedAreaCount) { this.lockedAreaCount = lockedAreaCount; }
    public Integer getSuspendedAreaCount() { return suspendedAreaCount; }
    public void setSuspendedAreaCount(Integer suspendedAreaCount) { this.suspendedAreaCount = suspendedAreaCount; }
}
