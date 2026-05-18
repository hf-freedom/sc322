package com.minesafety.enums;

public enum UserRole {
    INSPECTOR("巡检员"),
    SAFETY_MANAGER("安全主管"),
    ADMIN("管理员");

    private String description;

    UserRole(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
