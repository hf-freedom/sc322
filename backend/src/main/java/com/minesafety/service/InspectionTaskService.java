package com.minesafety.service;

import com.minesafety.entity.InspectionRoute;
import com.minesafety.entity.InspectionTask;
import com.minesafety.entity.User;
import com.minesafety.enums.RiskLevel;
import com.minesafety.enums.TaskStatus;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InspectionTaskService {

    @Autowired
    private DataStorage dataStorage;

    @Autowired
    private RouteService routeService;

    @Autowired
    private UserService userService;

    @Value("${mine.safety.inspection.task-timeout-minutes:30}")
    private int taskTimeoutMinutes;

    public List<InspectionTask> getAllTasks() {
        return dataStorage.getTasks().values().stream().collect(Collectors.toList());
    }

    public InspectionTask getTaskById(String id) {
        return dataStorage.getTasks().get(id);
    }

    public List<InspectionTask> getTasksByInspectorId(String inspectorId) {
        return dataStorage.getTasks().values().stream()
                .filter(t -> inspectorId.equals(t.getInspectorId()))
                .collect(Collectors.toList());
    }

    public List<InspectionTask> getTasksByStatus(TaskStatus status) {
        return dataStorage.getTasks().values().stream()
                .filter(t -> t.getStatus() == status)
                .collect(Collectors.toList());
    }

    public InspectionTask assignTask(String routeId, String inspectorId) {
        InspectionRoute route = routeService.getRouteById(routeId);
        if (route == null) {
            throw new RuntimeException("巡检路线不存在");
        }

        User inspector = userService.getUserById(inspectorId);
        if (inspector == null) {
            throw new RuntimeException("巡检人员不存在");
        }

        if ((route.getRiskLevel() == RiskLevel.HIGH || route.getRiskLevel() == RiskLevel.SEVERE)
                && !inspector.canHandleHighRisk()) {
            throw new RuntimeException("该巡检人员不具备高风险作业资质，无法分配此任务");
        }

        Calendar calendar = Calendar.getInstance();
        Date now = calendar.getTime();
        calendar.add(Calendar.MINUTE, taskTimeoutMinutes);
        Date deadline = calendar.getTime();

        InspectionTask task = new InspectionTask();
        task.setId(dataStorage.generateTaskId());
        task.setRouteId(routeId);
        task.setInspectorId(inspectorId);
        task.setInspectorName(inspector.getName());
        task.setStatus(TaskStatus.ASSIGNED);
        task.setAssignTime(now);
        task.setDeadline(deadline);
        task.setEscalated(false);

        dataStorage.getTasks().put(task.getId(), task);
        return task;
    }

    public InspectionTask startTask(String taskId) {
        InspectionTask task = dataStorage.getTasks().get(taskId);
        if (task == null) {
            throw new RuntimeException("任务不存在");
        }
        task.setStatus(TaskStatus.IN_PROGRESS);
        task.setStartTime(new Date());
        return task;
    }

    public InspectionTask completeTask(String taskId, String checkResult) {
        InspectionTask task = dataStorage.getTasks().get(taskId);
        if (task == null) {
            throw new RuntimeException("任务不存在");
        }
        task.setStatus(TaskStatus.COMPLETED);
        task.setCompleteTime(new Date());
        task.setCheckResult(checkResult);
        return task;
    }

    public void escalateTask(String taskId, String reason) {
        InspectionTask task = dataStorage.getTasks().get(taskId);
        if (task == null || task.getEscalated()) {
            return;
        }

        User manager = userService.getSafetyManager();
        if (manager != null) {
            task.setEscalated(true);
            task.setEscalationReason(reason);
            task.setEscalationTime(new Date());
            task.setSafetyManagerId(manager.getId());
            task.setStatus(TaskStatus.ESCALATED);
        }
    }

    public List<InspectionTask> checkAndEscalateTimeoutTasks() {
        Date now = new Date();
        List<InspectionTask> timeoutTasks = dataStorage.getTasks().values().stream()
                .filter(t -> (t.getStatus() == TaskStatus.ASSIGNED || t.getStatus() == TaskStatus.IN_PROGRESS)
                        && t.getDeadline() != null && t.getDeadline().before(now)
                        && !t.getEscalated())
                .collect(Collectors.toList());

        for (InspectionTask task : timeoutTasks) {
            escalateTask(task.getId(), "任务超时未完成");
            task.setStatus(TaskStatus.TIMEOUT);
        }

        return timeoutTasks;
    }

    public void deleteTask(String id) {
        dataStorage.getTasks().remove(id);
    }
}
