package com.minesafety.enums;

public enum AreaStatus {
    NORMAL("正常生产"),
    LOCKED("已锁定"),
    SUSPENDED("已停工");

    private String description;

    AreaStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
