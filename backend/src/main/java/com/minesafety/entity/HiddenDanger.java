package com.minesafety.entity;

import com.minesafety.enums.DangerStatus;
import com.minesafety.enums.RiskLevel;
import java.util.Date;
import java.util.List;

public class HiddenDanger {
    private String id;
    private String inspectionTaskId;
    private String areaId;
    private String areaName;
    private String equipmentId;
    private String equipmentName;
    private String discovererId;
    private String discovererName;
    private Date discoverTime;
    private RiskLevel riskLevel;
    private String description;
    private String location;
    private List<String> imageUrls;
    private DangerStatus status;
    private String rectificationTaskId;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getInspectionTaskId() { return inspectionTaskId; }
    public void setInspectionTaskId(String inspectionTaskId) { this.inspectionTaskId = inspectionTaskId; }
    public String getAreaId() { return areaId; }
    public void setAreaId(String areaId) { this.areaId = areaId; }
    public String getAreaName() { return areaName; }
    public void setAreaName(String areaName) { this.areaName = areaName; }
    public String getEquipmentId() { return equipmentId; }
    public void setEquipmentId(String equipmentId) { this.equipmentId = equipmentId; }
    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }
    public String getDiscovererId() { return discovererId; }
    public void setDiscovererId(String discovererId) { this.discovererId = discovererId; }
    public String getDiscovererName() { return discovererName; }
    public void setDiscovererName(String discovererName) { this.discovererName = discovererName; }
    public Date getDiscoverTime() { return discoverTime; }
    public void setDiscoverTime(Date discoverTime) { this.discoverTime = discoverTime; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public void setRiskLevel(RiskLevel riskLevel) { this.riskLevel = riskLevel; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
    public DangerStatus getStatus() { return status; }
    public void setStatus(DangerStatus status) { this.status = status; }
    public String getRectificationTaskId() { return rectificationTaskId; }
    public void setRectificationTaskId(String rectificationTaskId) { this.rectificationTaskId = rectificationTaskId; }
}
