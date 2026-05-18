package com.minesafety.storage;

import com.minesafety.entity.*;
import com.minesafety.enums.*;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class DataStorage {
    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final Map<String, Area> areas = new ConcurrentHashMap<>();
    private final Map<String, Equipment> equipments = new ConcurrentHashMap<>();
    private final Map<String, InspectionRoute> routes = new ConcurrentHashMap<>();
    private final Map<String, InspectionTask> tasks = new ConcurrentHashMap<>();
    private final Map<String, HiddenDanger> dangers = new ConcurrentHashMap<>();
    private final Map<String, RectificationTask> rectifications = new ConcurrentHashMap<>();
    private final List<StatisticsData> statisticsHistory = new ArrayList<>();

    private final AtomicInteger userIdGenerator = new AtomicInteger(1);
    private final AtomicInteger areaIdGenerator = new AtomicInteger(1);
    private final AtomicInteger equipmentIdGenerator = new AtomicInteger(1);
    private final AtomicInteger routeIdGenerator = new AtomicInteger(1);
    private final AtomicInteger taskIdGenerator = new AtomicInteger(1);
    private final AtomicInteger dangerIdGenerator = new AtomicInteger(1);
    private final AtomicInteger rectificationIdGenerator = new AtomicInteger(1);

    public String generateUserId() {
        return "U" + userIdGenerator.getAndIncrement();
    }
    public String generateAreaId() {
        return "A" + areaIdGenerator.getAndIncrement();
    }
    public String generateEquipmentId() {
        return "E" + equipmentIdGenerator.getAndIncrement();
    }
    public String generateRouteId() {
        return "R" + routeIdGenerator.getAndIncrement();
    }
    public String generateTaskId() {
        return "T" + taskIdGenerator.getAndIncrement();
    }
    public String generateDangerId() {
        return "D" + dangerIdGenerator.getAndIncrement();
    }
    public String generateRectificationId() {
        return "RE" + rectificationIdGenerator.getAndIncrement();
    }

    @PostConstruct
    public void init() {
        initUsers();
        initAreas();
        initEquipments();
        initRoutes();
    }

    private void initUsers() {
        User admin = new User();
        admin.setId(generateUserId());
        admin.setName("系统管理员");
        admin.setUsername("admin");
        admin.setPassword("admin123");
        admin.setRole(UserRole.ADMIN);
        admin.setPhone("13800000000");
        users.put(admin.getId(), admin);

        User manager = new User();
        manager.setId(generateUserId());
        manager.setName("李安全");
        manager.setUsername("manager");
        manager.setPassword("123456");
        manager.setRole(UserRole.SAFETY_MANAGER);
        manager.setPhone("13800000001");
        manager.getQualifications().add("HIGH_RISK_CERTIFIED");
        manager.getQualifications().add("SAFETY_MANAGER_CERT");
        users.put(manager.getId(), manager);

        User inspector1 = new User();
        inspector1.setId(generateUserId());
        inspector1.setName("张巡检");
        inspector1.setUsername("inspector1");
        inspector1.setPassword("123456");
        inspector1.setRole(UserRole.INSPECTOR);
        inspector1.setPhone("13800000002");
        inspector1.getQualifications().add("HIGH_RISK_CERTIFIED");
        users.put(inspector1.getId(), inspector1);

        User inspector2 = new User();
        inspector2.setId(generateUserId());
        inspector2.setName("王安全");
        inspector2.setUsername("inspector2");
        inspector2.setPassword("123456");
        inspector2.setRole(UserRole.INSPECTOR);
        inspector2.setPhone("13800000003");
        users.put(inspector2.getId(), inspector2);

        User inspector3 = new User();
        inspector3.setId(generateUserId());
        inspector3.setName("赵检测");
        inspector3.setUsername("inspector3");
        inspector3.setPassword("123456");
        inspector3.setRole(UserRole.INSPECTOR);
        inspector3.setPhone("13800000004");
        inspector3.getQualifications().add("HIGH_RISK_CERTIFIED");
        users.put(inspector3.getId(), inspector3);
    }

    private void initAreas() {
        Area area1 = new Area();
        area1.setId(generateAreaId());
        area1.setName("东区采矿场");
        area1.setLocation("矿区东部");
        area1.setRiskLevel(RiskLevel.HIGH);
        area1.setDescription("主要开采区域，包含爆破作业");
        area1.setInspectionFrequency(2);
        areas.put(area1.getId(), area1);

        Area area2 = new Area();
        area2.setId(generateAreaId());
        area2.setName("西区选矿厂");
        area2.setLocation("矿区西部");
        area2.setRiskLevel(RiskLevel.MEDIUM);
        area2.setDescription("矿石加工处理区域");
        area2.setInspectionFrequency(1);
        areas.put(area2.getId(), area2);

        Area area3 = new Area();
        area3.setId(generateAreaId());
        area3.setName("南区尾矿库");
        area3.setLocation("矿区南部");
        area3.setRiskLevel(RiskLevel.SEVERE);
        area3.setDescription("尾矿存储区域，高风险");
        area3.setInspectionFrequency(3);
        areas.put(area3.getId(), area3);

        Area area4 = new Area();
        area4.setId(generateAreaId());
        area4.setName("北区办公区");
        area4.setLocation("矿区北部");
        area4.setRiskLevel(RiskLevel.LOW);
        area4.setDescription("办公及生活区域");
        area4.setInspectionFrequency(1);
        areas.put(area4.getId(), area4);

        Area area5 = new Area();
        area5.setId(generateAreaId());
        area5.setName("中央仓库区");
        area5.setLocation("矿区中心");
        area5.setRiskLevel(RiskLevel.MEDIUM);
        area5.setDescription("物资存储及危险品仓库");
        area5.setInspectionFrequency(2);
        areas.put(area5.getId(), area5);
    }

    private void initEquipments() {
        String area1Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("东区采矿场")).findFirst().get();
        Equipment e1 = new Equipment();
        e1.setId(generateEquipmentId());
        e1.setName("挖掘机-001");
        e1.setType("大型挖掘设备");
        e1.setAreaId(area1Id);
        e1.setRiskLevel(RiskLevel.HIGH);
        e1.setModel("CAT-390");
        e1.setStatus("运行中");
        equipments.put(e1.getId(), e1);

        Equipment e2 = new Equipment();
        e2.setId(generateEquipmentId());
        e2.setName("装载机-002");
        e2.setType("装载设备");
        e2.setAreaId(area1Id);
        e2.setRiskLevel(RiskLevel.MEDIUM);
        e2.setModel("VOLVO-L220");
        e2.setStatus("运行中");
        equipments.put(e2.getId(), e2);

        String area2Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("西区选矿厂")).findFirst().get();
        Equipment e3 = new Equipment();
        e3.setId(generateEquipmentId());
        e3.setName("破碎机-001");
        e3.setType("破碎设备");
        e3.setAreaId(area2Id);
        e3.setRiskLevel(RiskLevel.HIGH);
        e3.setModel("颚式破碎机PE900");
        e3.setStatus("运行中");
        equipments.put(e3.getId(), e3);

        Equipment e4 = new Equipment();
        e4.setId(generateEquipmentId());
        e4.setName("球磨机-001");
        e4.setType("磨矿设备");
        e4.setAreaId(area2Id);
        e4.setRiskLevel(RiskLevel.MEDIUM);
        e4.setModel("MQG3600");
        e4.setStatus("运行中");
        equipments.put(e4.getId(), e4);

        String area3Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("南区尾矿库")).findFirst().get();
        Equipment e5 = new Equipment();
        e5.setId(generateEquipmentId());
        e5.setName("尾矿泵-001");
        e5.setType("输送设备");
        e5.setAreaId(area3Id);
        e5.setRiskLevel(RiskLevel.SEVERE);
        e5.setModel("IS200-150");
        e5.setStatus("运行中");
        equipments.put(e5.getId(), e5);

        String area5Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("中央仓库区")).findFirst().get();
        Equipment e6 = new Equipment();
        e6.setId(generateEquipmentId());
        e6.setName("消防系统-001");
        e6.setType("安全设备");
        e6.setAreaId(area5Id);
        e6.setRiskLevel(RiskLevel.MEDIUM);
        e6.setModel("自动喷淋系统");
        e6.setStatus("正常");
        equipments.put(e6.getId(), e6);
    }

    private void initRoutes() {
        String area1Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("东区采矿场")).findFirst().get();
        InspectionRoute route1 = new InspectionRoute();
        route1.setId(generateRouteId());
        route1.setName("东区采矿场日常巡检路线");
        route1.setAreaId(area1Id);
        route1.setRiskLevel(RiskLevel.HIGH);
        route1.setDescription("覆盖东区采矿场主要设备和作业面");
        route1.setEstimatedTimeMinutes(45);
        route1.setCreateTime(new Date());
        route1.setEquipmentIds(new ArrayList<>());
        equipments.values().stream().filter(e -> e.getAreaId().equals(area1Id)).forEach(e -> route1.getEquipmentIds().add(e.getId()));
        routes.put(route1.getId(), route1);

        String area2Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("西区选矿厂")).findFirst().get();
        InspectionRoute route2 = new InspectionRoute();
        route2.setId(generateRouteId());
        route2.setName("西区选矿厂巡检路线");
        route2.setAreaId(area2Id);
        route2.setRiskLevel(RiskLevel.MEDIUM);
        route2.setDescription("覆盖选矿厂所有生产设备");
        route2.setEstimatedTimeMinutes(30);
        route2.setCreateTime(new Date());
        route2.setEquipmentIds(new ArrayList<>());
        equipments.values().stream().filter(e -> e.getAreaId().equals(area2Id)).forEach(e -> route2.getEquipmentIds().add(e.getId()));
        routes.put(route2.getId(), route2);

        String area3Id = areas.keySet().stream().filter(k -> areas.get(k).getName().equals("南区尾矿库")).findFirst().get();
        InspectionRoute route3 = new InspectionRoute();
        route3.setId(generateRouteId());
        route3.setName("南区尾矿库重点巡检路线");
        route3.setAreaId(area3Id);
        route3.setRiskLevel(RiskLevel.SEVERE);
        route3.setDescription("尾矿库重点区域巡检，需要高风险资质");
        route3.setEstimatedTimeMinutes(60);
        route3.setCreateTime(new Date());
        route3.setEquipmentIds(new ArrayList<>());
        equipments.values().stream().filter(e -> e.getAreaId().equals(area3Id)).forEach(e -> route3.getEquipmentIds().add(e.getId()));
        routes.put(route3.getId(), route3);
    }

    public Map<String, User> getUsers() { return users; }
    public Map<String, Area> getAreas() { return areas; }
    public Map<String, Equipment> getEquipments() { return equipments; }
    public Map<String, InspectionRoute> getRoutes() { return routes; }
    public Map<String, InspectionTask> getTasks() { return tasks; }
    public Map<String, HiddenDanger> getDangers() { return dangers; }
    public Map<String, RectificationTask> getRectifications() { return rectifications; }
    public List<StatisticsData> getStatisticsHistory() { return statisticsHistory; }
}
