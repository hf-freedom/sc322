package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.Equipment;
import com.minesafety.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipments")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @GetMapping
    public Result<List<Equipment>> getAllEquipments() {
        return Result.success(equipmentService.getAllEquipments());
    }

    @GetMapping("/{id}")
    public Result<Equipment> getEquipmentById(@PathVariable String id) {
        return Result.success(equipmentService.getEquipmentById(id));
    }

    @GetMapping("/area/{areaId}")
    public Result<List<Equipment>> getEquipmentsByAreaId(@PathVariable String areaId) {
        return Result.success(equipmentService.getEquipmentsByAreaId(areaId));
    }

    @GetMapping("/type/{type}")
    public Result<List<Equipment>> getEquipmentsByType(@PathVariable String type) {
        return Result.success(equipmentService.getEquipmentsByType(type));
    }

    @PostMapping
    public Result<Equipment> createEquipment(@RequestBody Equipment equipment) {
        return Result.success(equipmentService.createEquipment(equipment));
    }

    @PutMapping("/{id}")
    public Result<Equipment> updateEquipment(@PathVariable String id, @RequestBody Equipment equipment) {
        equipment.setId(id);
        return Result.success(equipmentService.updateEquipment(equipment));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteEquipment(@PathVariable String id) {
        equipmentService.deleteEquipment(id);
        return Result.success();
    }
}
