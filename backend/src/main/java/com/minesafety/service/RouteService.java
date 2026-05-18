package com.minesafety.service;

import com.minesafety.entity.Area;
import com.minesafety.entity.Equipment;
import com.minesafety.entity.InspectionRoute;
import com.minesafety.enums.RiskLevel;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RouteService {

    @Autowired
    private DataStorage dataStorage;

    @Autowired
    private AreaService areaService;

    @Autowired
    private EquipmentService equipmentService;

    public List<InspectionRoute> getAllRoutes() {
        return dataStorage.getRoutes().values().stream().collect(Collectors.toList());
    }

    public InspectionRoute getRouteById(String id) {
        return dataStorage.getRoutes().get(id);
    }

    public List<InspectionRoute> getRoutesByAreaId(String areaId) {
        return dataStorage.getRoutes().values().stream()
                .filter(r -> areaId.equals(r.getAreaId()))
                .collect(Collectors.toList());
    }

    public List<InspectionRoute> getRoutesByRiskLevel(RiskLevel riskLevel) {
        return dataStorage.getRoutes().values().stream()
                .filter(r -> r.getRiskLevel() == riskLevel)
                .collect(Collectors.toList());
    }

    public List<InspectionRoute> generateRoutes(String areaId, RiskLevel riskLevel, String equipmentType) {
        Area area = areaService.getAreaById(areaId);
        if (area == null) {
            return new ArrayList<>();
        }

        List<Equipment> equipments = equipmentService.getEquipmentsByAreaId(areaId);
        if (equipmentType != null && !equipmentType.isEmpty()) {
            equipments = equipments.stream()
                    .filter(e -> equipmentType.equals(e.getType()))
                    .collect(Collectors.toList());
        }

        RiskLevel routeRiskLevel = riskLevel != null ? riskLevel : area.getRiskLevel();

        InspectionRoute route = new InspectionRoute();
        route.setId(dataStorage.generateRouteId());
        route.setName(area.getName() + " - " + routeRiskLevel.getDescription() + "巡检路线");
        route.setAreaId(areaId);
        route.setRiskLevel(routeRiskLevel);
        route.setDescription("根据区域、风险等级、设备类型生成的巡检路线");
        route.setEstimatedTimeMinutes(equipments.size() * 15);
        route.setCreateTime(new Date());
        route.setEquipmentIds(equipments.stream().map(Equipment::getId).collect(Collectors.toList()));

        dataStorage.getRoutes().put(route.getId(), route);
        List<InspectionRoute> result = new ArrayList<>();
        result.add(route);
        return result;
    }

    public InspectionRoute createRoute(InspectionRoute route) {
        route.setId(dataStorage.generateRouteId());
        route.setCreateTime(new Date());
        dataStorage.getRoutes().put(route.getId(), route);
        return route;
    }

    public InspectionRoute updateRoute(InspectionRoute route) {
        dataStorage.getRoutes().put(route.getId(), route);
        return route;
    }

    public void deleteRoute(String id) {
        dataStorage.getRoutes().remove(id);
    }
}
