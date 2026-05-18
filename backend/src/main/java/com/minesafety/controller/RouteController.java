package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.InspectionRoute;
import com.minesafety.enums.RiskLevel;
import com.minesafety.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping
    public Result<List<InspectionRoute>> getAllRoutes() {
        return Result.success(routeService.getAllRoutes());
    }

    @GetMapping("/{id}")
    public Result<InspectionRoute> getRouteById(@PathVariable String id) {
        return Result.success(routeService.getRouteById(id));
    }

    @GetMapping("/area/{areaId}")
    public Result<List<InspectionRoute>> getRoutesByAreaId(@PathVariable String areaId) {
        return Result.success(routeService.getRoutesByAreaId(areaId));
    }

    @GetMapping("/risk-level/{level}")
    public Result<List<InspectionRoute>> getRoutesByRiskLevel(@PathVariable RiskLevel level) {
        return Result.success(routeService.getRoutesByRiskLevel(level));
    }

    @PostMapping("/generate")
    public Result<List<InspectionRoute>> generateRoutes(@RequestBody Map<String, String> params) {
        String areaId = params.get("areaId");
        RiskLevel riskLevel = params.get("riskLevel") != null ? RiskLevel.valueOf(params.get("riskLevel")) : null;
        String equipmentType = params.get("equipmentType");
        return Result.success(routeService.generateRoutes(areaId, riskLevel, equipmentType));
    }

    @PostMapping
    public Result<InspectionRoute> createRoute(@RequestBody InspectionRoute route) {
        return Result.success(routeService.createRoute(route));
    }

    @PutMapping("/{id}")
    public Result<InspectionRoute> updateRoute(@PathVariable String id, @RequestBody InspectionRoute route) {
        route.setId(id);
        return Result.success(routeService.updateRoute(route));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteRoute(@PathVariable String id) {
        routeService.deleteRoute(id);
        return Result.success();
    }
}
