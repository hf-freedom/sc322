package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.Area;
import com.minesafety.enums.RiskLevel;
import com.minesafety.service.AreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/areas")
public class AreaController {

    @Autowired
    private AreaService areaService;

    @GetMapping
    public Result<List<Area>> getAllAreas() {
        return Result.success(areaService.getAllAreas());
    }

    @GetMapping("/{id}")
    public Result<Area> getAreaById(@PathVariable String id) {
        return Result.success(areaService.getAreaById(id));
    }

    @GetMapping("/high-risk")
    public Result<List<Area>> getHighRiskAreas() {
        return Result.success(areaService.getHighRiskAreas());
    }

    @GetMapping("/risk-level/{level}")
    public Result<List<Area>> getAreasByRiskLevel(@PathVariable RiskLevel level) {
        return Result.success(areaService.getAreasByRiskLevel(level));
    }

    @PostMapping
    public Result<Area> createArea(@RequestBody Area area) {
        return Result.success(areaService.createArea(area));
    }

    @PutMapping("/{id}")
    public Result<Area> updateArea(@PathVariable String id, @RequestBody Area area) {
        area.setId(id);
        return Result.success(areaService.updateArea(area));
    }

    @PostMapping("/{id}/lock")
    public Result<Void> lockArea(@PathVariable String id, @RequestBody Map<String, String> params) {
        areaService.lockArea(id, params.get("reason"));
        return Result.success();
    }

    @PostMapping("/{id}/suspend")
    public Result<Void> suspendArea(@PathVariable String id, @RequestBody Map<String, String> params) {
        areaService.suspendArea(id, params.get("reason"));
        return Result.success();
    }

    @PostMapping("/{id}/unlock")
    public Result<Void> unlockArea(@PathVariable String id) {
        areaService.unlockArea(id);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteArea(@PathVariable String id) {
        areaService.deleteArea(id);
        return Result.success();
    }
}
