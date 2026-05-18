package com.minesafety.entity;

import com.minesafety.enums.AreaStatus;
import com.minesafety.enums.RiskLevel;
import java.util.Date;

public class Area {
    private String id;
    private String name;
    private String location;
    private RiskLevel riskLevel;
    private AreaStatus status;
    private String description;
    private Integer inspectionFrequency;
    private Date lastInspectionTime;
    private Integer consecutiveDangerCount;
    private String lockedReason;
    private Date lockTime;

    public Area() {
        this.inspectionFrequency = 1;
        this.consecutiveDangerCount = 0;
        this.status = AreaStatus.NORMAL;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public void setRiskLevel(RiskLevel riskLevel) { this.riskLevel = riskLevel; }
    public AreaStatus getStatus() { return status; }
    public void setStatus(AreaStatus status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getInspectionFrequency() { return inspectionFrequency; }
    public void setInspectionFrequency(Integer inspectionFrequency) { this.inspectionFrequency = inspectionFrequency; }
    public Date getLastInspectionTime() { return lastInspectionTime; }
    public void setLastInspectionTime(Date lastInspectionTime) { this.lastInspectionTime = lastInspectionTime; }
    public Integer getConsecutiveDangerCount() { return consecutiveDangerCount; }
    public void setConsecutiveDangerCount(Integer consecutiveDangerCount) { this.consecutiveDangerCount = consecutiveDangerCount; }
    public String getLockedReason() { return lockedReason; }
    public void setLockedReason(String lockedReason) { this.lockedReason = lockedReason; }
    public Date getLockTime() { return lockTime; }
    public void setLockTime(Date lockTime) { this.lockTime = lockTime; }
}
