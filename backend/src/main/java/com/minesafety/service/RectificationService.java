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
public class RectificationService {

    @Autowired
    private DataStorage dataStorage;

    @Autowired
    private UserService userService;

    @Autowired
    private AreaService areaService;

    @Autowired
    private DangerService dangerService;

    public List<RectificationTask> getAllRectifications() {
        return dataStorage.getRectifications().values().stream().collect(Collectors.toList());
    }

    public RectificationTask getRectificationById(String id) {
        return dataStorage.getRectifications().get(id);
    }

    public RectificationTask createRectificationTask(HiddenDanger danger) {
        User responsible = userService.getAllUsers().stream()
                .filter(u -> u.getRole() == UserRole.INSPECTOR || u.getRole() == UserRole.SAFETY_MANAGER)
                .findFirst().orElse(null);

        Calendar calendar = Calendar.getInstance();
        Date now = calendar.getTime();
        calendar.add(Calendar.HOUR, 24);
        Date deadline = calendar.getTime();

        RectificationTask rectTask = new RectificationTask();
        rectTask.setId(dataStorage.generateRectificationId());
        rectTask.setDangerId(danger.getId());
        rectTask.setAreaId(danger.getAreaId());
        rectTask.setDescription(danger.getDescription());
        rectTask.setRequirement("请在24小时内完成整改并提交复查申请");
        rectTask.setCreateTime(now);
        rectTask.setDeadline(deadline);
        rectTask.setStatus(DangerStatus.RECTIFYING);

        if (responsible != null) {
            rectTask.setResponsiblePersonId(responsible.getId());
            rectTask.setResponsiblePersonName(responsible.getName());
        }

        dataStorage.getRectifications().put(rectTask.getId(), rectTask);
        return rectTask;
    }

    public RectificationTask submitRectification(String rectId, String measure) {
        RectificationTask rect = dataStorage.getRectifications().get(rectId);
        if (rect == null) {
            throw new RuntimeException("整改任务不存在");
        }
        rect.setRectificationMeasure(measure);
        rect.setSubmitTime(new Date());
        rect.setStatus(DangerStatus.RECHECKING);
        return rect;
    }

    public RectificationTask recheckRectification(String rectId, String recheckerId, String result, boolean passed) {
        RectificationTask rect = dataStorage.getRectifications().get(rectId);
        if (rect == null) {
            throw new RuntimeException("整改任务不存在");
        }

        User rechecker = userService.getUserById(recheckerId);
        rect.setRecheckPersonId(recheckerId);
        if (rechecker != null) {
            rect.setRecheckPersonName(rechecker.getName());
        }
        rect.setRecheckTime(new Date());
        rect.setRecheckResult(result);

        if (passed) {
            rect.setStatus(DangerStatus.CLOSED);
            rect.setClosePersonId(recheckerId);
            rect.setClosePersonName(rechecker != null ? rechecker.getName() : null);
            rect.setCloseTime(new Date());

            HiddenDanger danger = dangerService.getDangerById(rect.getDangerId());
            if (danger != null) {
                danger.setStatus(DangerStatus.CLOSED);
            }

            Area area = areaService.getAreaById(rect.getAreaId());
            if (area != null) {
                boolean hasOtherOpenDangers = dangerService.getDangersByAreaId(rect.getAreaId()).stream()
                        .anyMatch(d -> d.getStatus() != DangerStatus.CLOSED && !d.getId().equals(rect.getDangerId()));
                if (!hasOtherOpenDangers) {
                    areaService.unlockArea(rect.getAreaId());
                    areaService.resetDangerCount(rect.getAreaId());
                }
            }
        } else {
            rect.setStatus(DangerStatus.REJECTED);
            rect.setRejectReason(result);
        }

        return rect;
    }

    public List<RectificationTask> getRectificationsByStatus(DangerStatus status) {
        return dataStorage.getRectifications().values().stream()
                .filter(r -> r.getStatus() == status)
                .collect(Collectors.toList());
    }

    public void deleteRectification(String id) {
        dataStorage.getRectifications().remove(id);
    }
}
