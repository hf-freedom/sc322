package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.InspectionTask;
import com.minesafety.enums.TaskStatus;
import com.minesafety.service.InspectionTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class InspectionTaskController {

    @Autowired
    private InspectionTaskService inspectionTaskService;

    @GetMapping
    public Result<List<InspectionTask>> getAllTasks() {
        return Result.success(inspectionTaskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public Result<InspectionTask> getTaskById(@PathVariable String id) {
        return Result.success(inspectionTaskService.getTaskById(id));
    }

    @GetMapping("/inspector/{inspectorId}")
    public Result<List<InspectionTask>> getTasksByInspectorId(@PathVariable String inspectorId) {
        return Result.success(inspectionTaskService.getTasksByInspectorId(inspectorId));
    }

    @GetMapping("/status/{status}")
    public Result<List<InspectionTask>> getTasksByStatus(@PathVariable TaskStatus status) {
        return Result.success(inspectionTaskService.getTasksByStatus(status));
    }

    @PostMapping("/assign")
    public Result<InspectionTask> assignTask(@RequestBody Map<String, String> params) {
        try {
            String routeId = params.get("routeId");
            String inspectorId = params.get("inspectorId");
            return Result.success(inspectionTaskService.assignTask(routeId, inspectorId));
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/start")
    public Result<InspectionTask> startTask(@PathVariable String id) {
        return Result.success(inspectionTaskService.startTask(id));
    }

    @PostMapping("/{id}/complete")
    public Result<InspectionTask> completeTask(@PathVariable String id, @RequestBody Map<String, String> params) {
        String checkResult = params.get("checkResult");
        return Result.success(inspectionTaskService.completeTask(id, checkResult));
    }

    @PostMapping("/{id}/escalate")
    public Result<Void> escalateTask(@PathVariable String id, @RequestBody Map<String, String> params) {
        String reason = params.get("reason");
        inspectionTaskService.escalateTask(id, reason);
        return Result.success();
    }

    @PostMapping("/check-timeout")
    public Result<List<InspectionTask>> checkTimeoutTasks() {
        return Result.success(inspectionTaskService.checkAndEscalateTimeoutTasks());
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteTask(@PathVariable String id) {
        inspectionTaskService.deleteTask(id);
        return Result.success();
    }
}
