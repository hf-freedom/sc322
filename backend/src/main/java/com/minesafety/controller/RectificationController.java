package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.RectificationTask;
import com.minesafety.enums.DangerStatus;
import com.minesafety.service.RectificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rectifications")
public class RectificationController {

    @Autowired
    private RectificationService rectificationService;

    @GetMapping
    public Result<List<RectificationTask>> getAllRectifications() {
        return Result.success(rectificationService.getAllRectifications());
    }

    @GetMapping("/{id}")
    public Result<RectificationTask> getRectificationById(@PathVariable String id) {
        return Result.success(rectificationService.getRectificationById(id));
    }

    @GetMapping("/status/{status}")
    public Result<List<RectificationTask>> getRectificationsByStatus(@PathVariable DangerStatus status) {
        return Result.success(rectificationService.getRectificationsByStatus(status));
    }

    @PostMapping("/{id}/submit")
    public Result<RectificationTask> submitRectification(@PathVariable String id, @RequestBody Map<String, String> params) {
        String measure = params.get("measure");
        return Result.success(rectificationService.submitRectification(id, measure));
    }

    @PostMapping("/{id}/recheck")
    public Result<RectificationTask> recheckRectification(@PathVariable String id, @RequestBody Map<String, Object> params) {
        String recheckerId = (String) params.get("recheckerId");
        String result = (String) params.get("result");
        boolean passed = (Boolean) params.getOrDefault("passed", false);
        return Result.success(rectificationService.recheckRectification(id, recheckerId, result, passed));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteRectification(@PathVariable String id) {
        rectificationService.deleteRectification(id);
        return Result.success();
    }
}
