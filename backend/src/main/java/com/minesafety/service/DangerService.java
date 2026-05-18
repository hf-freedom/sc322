package com.minesafety.service;

import com.minesafety.entity.*;
import com.minesafety.enums.*;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DangerService {

    @Autowired
    private DataStorage dataStorage;

    @Autowired
    private AreaService areaService;

    @Autowired
    private RectificationService rectificationService;

    public List<HiddenDanger> getAllDangers() {
        return dataStorage.getDangers().values().stream().collect(Collectors.toList());
    }

    public HiddenDanger getDangerById(String id) {
        return dataStorage.getDangers().get(id);
    }

    public List<HiddenDanger> getDangersByAreaId(String areaId) {
        return dataStorage.getDangers().values().stream()
                .filter(d -> areaId.equals(d.getAreaId()))
                .collect(Collectors.toList());
    }

    public List<HiddenDanger> getDangersByStatus(DangerStatus status) {
        return dataStorage.getDangers().values().stream()
                .filter(d -> d.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<HiddenDanger> getUnclosedDangers() {
        return dataStorage.getDangers().values().stream()
                .filter(d -> d.getStatus() != DangerStatus.CLOSED)
                .collect(Collectors.toList());
    }

    public HiddenDanger submitDanger(HiddenDanger danger) {
        danger.setId(dataStorage.generateDangerId());
        danger.setDiscoverTime(new Date());
        danger.setStatus(DangerStatus.SUBMITTED);

        Area area = areaService.getAreaById(danger.getAreaId());
        if (area != null) {
            danger.setAreaName(area.getName());
        }

        Equipment equipment = dataStorage.getEquipments().get(danger.getEquipmentId());
        if (equipment != null) {
            danger.setEquipmentName(equipment.getName());
        }

        dataStorage.getDangers().put(danger.getId(), danger);

        areaService.incrementDangerCount(danger.getAreaId());

        areaService.lockArea(danger.getAreaId(), "发现隐患：" + danger.getDescription());

        if (danger.getRiskLevel() == RiskLevel.SEVERE) {
            areaService.suspendArea(danger.getAreaId(), "发现严重隐患：" + danger.getDescription());
        }

        RectificationTask rectTask = rectificationService.createRectificationTask(danger);
        danger.setRectificationTaskId(rectTask.getId());

        return danger;
    }

    public HiddenDanger updateDangerStatus(String dangerId, DangerStatus status) {
        HiddenDanger danger = dataStorage.getDangers().get(dangerId);
        if (danger == null) {
            throw new RuntimeException("隐患不存在");
        }
        danger.setStatus(status);
        return danger;
    }

    public void deleteDanger(String id) {
        dataStorage.getDangers().remove(id);
    }
}
