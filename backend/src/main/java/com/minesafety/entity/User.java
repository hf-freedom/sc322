package com.minesafety.entity;

import com.minesafety.enums.UserRole;
import java.util.List;
import java.util.ArrayList;

public class User {
    private String id;
    private String name;
    private String username;
    private String password;
    private UserRole role;
    private List<String> qualifications;
    private String phone;
    private Boolean available;

    public User() {
        this.qualifications = new ArrayList<>();
        this.available = true;
    }

    public boolean hasQualification(String qualification) {
        return qualifications != null && qualifications.contains(qualification);
    }

    public boolean canHandleHighRisk() {
        return qualifications != null && qualifications.contains("HIGH_RISK_CERTIFIED");
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    public List<String> getQualifications() { return qualifications; }
    public void setQualifications(List<String> qualifications) { this.qualifications = qualifications; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }
}
