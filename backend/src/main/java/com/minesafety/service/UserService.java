package com.minesafety.service;

import com.minesafety.entity.User;
import com.minesafety.enums.UserRole;
import com.minesafety.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private DataStorage dataStorage;

    public List<User> getAllUsers() {
        return dataStorage.getUsers().values().stream().collect(Collectors.toList());
    }

    public User getUserById(String id) {
        return dataStorage.getUsers().get(id);
    }

    public User login(String username, String password) {
        return dataStorage.getUsers().values().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst().orElse(null);
    }

    public List<User> getInspectors(boolean highRiskQualified) {
        return dataStorage.getUsers().values().stream()
                .filter(u -> u.getRole() == UserRole.INSPECTOR)
                .filter(u -> !highRiskQualified || u.canHandleHighRisk())
                .filter(User::getAvailable)
                .collect(Collectors.toList());
    }

    public User getSafetyManager() {
        return dataStorage.getUsers().values().stream()
                .filter(u -> u.getRole() == UserRole.SAFETY_MANAGER)
                .findFirst().orElse(null);
    }

    public User createUser(User user) {
        user.setId(dataStorage.generateUserId());
        dataStorage.getUsers().put(user.getId(), user);
        return user;
    }

    public User updateUser(User user) {
        dataStorage.getUsers().put(user.getId(), user);
        return user;
    }

    public void deleteUser(String id) {
        dataStorage.getUsers().remove(id);
    }
}
