package com.minesafety.service;

import com.minesafety.entity.Equipment;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentService {

    @Autowired
    private DataStorage dataStorage;

    public List<Equipment> getAllEquipments() {
        return dataStorage.getEquipments().values().stream().collect(Collectors.toList());
    }

    public Equipment getEquipmentById(String id) {
        return dataStorage.getEquipments().get(id);
    }

    public List<Equipment> getEquipmentsByAreaId(String areaId) {
        return dataStorage.getEquipments().values().stream()
                .filter(e -> areaId.equals(e.getAreaId()))
                .collect(Collectors.toList());
    }

    public List<Equipment> getEquipmentsByType(String type) {
        return dataStorage.getEquipments().values().stream()
                .filter(e -> type.equals(e.getType()))
                .collect(Collectors.toList());
    }

    public Equipment createEquipment(Equipment equipment) {
        equipment.setId(dataStorage.generateEquipmentId());
        dataStorage.getEquipments().put(equipment.getId(), equipment);
        return equipment;
    }

    public Equipment updateEquipment(Equipment equipment) {
        dataStorage.getEquipments().put(equipment.getId(), equipment);
        return equipment;
    }

    public void deleteEquipment(String id) {
        dataStorage.getEquipments().remove(id);
    }
}
