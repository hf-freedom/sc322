package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.HiddenDanger;
import com.minesafety.enums.DangerStatus;
import com.minesafety.service.DangerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dangers")
public class DangerController {

    @Autowired
    private DangerService dangerService;

    @GetMapping
    public Result<List<HiddenDanger>> getAllDangers() {
        return Result.success(dangerService.getAllDangers());
    }

    @GetMapping("/{id}")
    public Result<HiddenDanger> getDangerById(@PathVariable String id) {
        return Result.success(dangerService.getDangerById(id));
    }

    @GetMapping("/area/{areaId}")
    public Result<List<HiddenDanger>> getDangersByAreaId(@PathVariable String areaId) {
        return Result.success(dangerService.getDangersByAreaId(areaId));
    }

    @GetMapping("/status/{status}")
    public Result<List<HiddenDanger>> getDangersByStatus(@PathVariable DangerStatus status) {
        return Result.success(dangerService.getDangersByStatus(status));
    }

    @GetMapping("/unclosed")
    public Result<List<HiddenDanger>> getUnclosedDangers() {
        return Result.success(dangerService.getUnclosedDangers());
    }

    @PostMapping
    public Result<HiddenDanger> submitDanger(@RequestBody HiddenDanger danger) {
        return Result.success(dangerService.submitDanger(danger));
    }

    @PutMapping("/{id}/status")
    public Result<HiddenDanger> updateDangerStatus(@PathVariable String id, @RequestBody HiddenDanger danger) {
        return Result.success(dangerService.updateDangerStatus(id, danger.getStatus()));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteDanger(@PathVariable String id) {
        dangerService.deleteDanger(id);
        return Result.success();
    }
}
