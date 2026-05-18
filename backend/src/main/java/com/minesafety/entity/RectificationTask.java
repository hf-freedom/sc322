package com.minesafety.entity;

import com.minesafety.enums.DangerStatus;
import java.util.Date;

public class RectificationTask {
    private String id;
    private String dangerId;
    private String areaId;
    private String description;
    private String requirement;
    private String responsiblePersonId;
    private String responsiblePersonName;
    private Date createTime;
    private Date deadline;
    private DangerStatus status;
    private String rectificationMeasure;
    private Date submitTime;
    private String recheckPersonId;
    private String recheckPersonName;
    private Date recheckTime;
    private String recheckResult;
    private String closePersonId;
    private String closePersonName;
    private Date closeTime;
    private String rejectReason;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDangerId() { return dangerId; }
    public void setDangerId(String dangerId) { this.dangerId = dangerId; }
    public String getAreaId() { return areaId; }
    public void setAreaId(String areaId) { this.areaId = areaId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRequirement() { return requirement; }
    public void setRequirement(String requirement) { this.requirement = requirement; }
    public String getResponsiblePersonId() { return responsiblePersonId; }
    public void setResponsiblePersonId(String responsiblePersonId) { this.responsiblePersonId = responsiblePersonId; }
    public String getResponsiblePersonName() { return responsiblePersonName; }
    public void setResponsiblePersonName(String responsiblePersonName) { this.responsiblePersonName = responsiblePersonName; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public DangerStatus getStatus() { return status; }
    public void setStatus(DangerStatus status) { this.status = status; }
    public String getRectificationMeasure() { return rectificationMeasure; }
    public void setRectificationMeasure(String rectificationMeasure) { this.rectificationMeasure = rectificationMeasure; }
    public Date getSubmitTime() { return submitTime; }
    public void setSubmitTime(Date submitTime) { this.submitTime = submitTime; }
    public String getRecheckPersonId() { return recheckPersonId; }
    public void setRecheckPersonId(String recheckPersonId) { this.recheckPersonId = recheckPersonId; }
    public String getRecheckPersonName() { return recheckPersonName; }
    public void setRecheckPersonName(String recheckPersonName) { this.recheckPersonName = recheckPersonName; }
    public Date getRecheckTime() { return recheckTime; }
    public void setRecheckTime(Date recheckTime) { this.recheckTime = recheckTime; }
    public String getRecheckResult() { return recheckResult; }
    public void setRecheckResult(String recheckResult) { this.recheckResult = recheckResult; }
    public String getClosePersonId() { return closePersonId; }
    public void setClosePersonId(String closePersonId) { this.closePersonId = closePersonId; }
    public String getClosePersonName() { return closePersonName; }
    public void setClosePersonName(String closePersonName) { this.closePersonName = closePersonName; }
    public Date getCloseTime() { return closeTime; }
    public void setCloseTime(Date closeTime) { this.closeTime = closeTime; }
    public String getRejectReason() { return rejectReason; }
    public void setRejectReason(String rejectReason) { this.rejectReason = rejectReason; }
}
