package com.minesafety.entity;

import com.minesafety.enums.TaskStatus;
import java.util.Date;

public class InspectionTask {
    private String id;
    private String routeId;
    private String inspectorId;
    private String inspectorName;
    private TaskStatus status;
    private Date assignTime;
    private Date startTime;
    private Date completeTime;
    private Date deadline;
    private String remark;
    private Boolean escalated;
    private String escalationReason;
    private Date escalationTime;
    private String safetyManagerId;
    private String checkResult;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }
    public String getInspectorId() { return inspectorId; }
    public void setInspectorId(String inspectorId) { this.inspectorId = inspectorId; }
    public String getInspectorName() { return inspectorName; }
    public void setInspectorName(String inspectorName) { this.inspectorName = inspectorName; }
    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public Date getAssignTime() { return assignTime; }
    public void setAssignTime(Date assignTime) { this.assignTime = assignTime; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getCompleteTime() { return completeTime; }
    public void setCompleteTime(Date completeTime) { this.completeTime = completeTime; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Boolean getEscalated() { return escalated; }
    public void setEscalated(Boolean escalated) { this.escalated = escalated; }
    public String getEscalationReason() { return escalationReason; }
    public void setEscalationReason(String escalationReason) { this.escalationReason = escalationReason; }
    public Date getEscalationTime() { return escalationTime; }
    public void setEscalationTime(Date escalationTime) { this.escalationTime = escalationTime; }
    public String getSafetyManagerId() { return safetyManagerId; }
    public void setSafetyManagerId(String safetyManagerId) { this.safetyManagerId = safetyManagerId; }
    public String getCheckResult() { return checkResult; }
    public void setCheckResult(String checkResult) { this.checkResult = checkResult; }
}
