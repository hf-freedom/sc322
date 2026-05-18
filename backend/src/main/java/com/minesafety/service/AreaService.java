package com.minesafety.service;

import com.minesafety.entity.Area;
import com.minesafety.enums.AreaStatus;
import com.minesafety.enums.RiskLevel;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AreaService {

    @Autowired
    private DataStorage dataStorage;

    public List<Area> getAllAreas() {
        return dataStorage.getAreas().values().stream().collect(Collectors.toList());
    }

    public Area getAreaById(String id) {
        return dataStorage.getAreas().get(id);
    }

    public List<Area> getAreasByRiskLevel(RiskLevel riskLevel) {
        return dataStorage.getAreas().values().stream()
                .filter(a -> a.getRiskLevel() == riskLevel)
                .collect(Collectors.toList());
    }

    public List<Area> getHighRiskAreas() {
        return dataStorage.getAreas().values().stream()
                .filter(a -> a.getRiskLevel() == RiskLevel.HIGH || a.getRiskLevel() == RiskLevel.SEVERE)
                .collect(Collectors.toList());
    }

    public Area createArea(Area area) {
        area.setId(dataStorage.generateAreaId());
        area.setStatus(AreaStatus.NORMAL);
        area.setConsecutiveDangerCount(0);
        if (area.getInspectionFrequency() == null) {
            area.setInspectionFrequency(1);
        }
        dataStorage.getAreas().put(area.getId(), area);
        return area;
    }

    public Area updateArea(Area area) {
        dataStorage.getAreas().put(area.getId(), area);
        return area;
    }

    public void lockArea(String areaId, String reason) {
        Area area = dataStorage.getAreas().get(areaId);
        if (area != null) {
            area.setStatus(AreaStatus.LOCKED);
            area.setLockedReason(reason);
            area.setLockTime(new Date());
        }
    }

    public void suspendArea(String areaId, String reason) {
        Area area = dataStorage.getAreas().get(areaId);
        if (area != null) {
            area.setStatus(AreaStatus.SUSPENDED);
            area.setLockedReason(reason);
            area.setLockTime(new Date());
        }
    }

    public void unlockArea(String areaId) {
        Area area = dataStorage.getAreas().get(areaId);
        if (area != null) {
            area.setStatus(AreaStatus.NORMAL);
            area.setLockedReason(null);
            area.setLockTime(null);
        }
    }

    public void incrementDangerCount(String areaId) {
        Area area = dataStorage.getAreas().get(areaId);
        if (area != null) {
            area.setConsecutiveDangerCount(area.getConsecutiveDangerCount() + 1);
            if (area.getConsecutiveDangerCount() >= 2) {
                area.setInspectionFrequency(area.getInspectionFrequency() * 2);
            }
        }
    }

    public void resetDangerCount(String areaId) {
        Area area = dataStorage.getAreas().get(areaId);
        if (area != null) {
            area.setConsecutiveDangerCount(0);
            area.setInspectionFrequency(1);
        }
    }

    public void deleteArea(String id) {
        dataStorage.getAreas().remove(id);
    }
}
