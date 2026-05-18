package com.minesafety.enums;

public enum TaskStatus {
    PENDING("待分配"),
    ASSIGNED("已分配"),
    IN_PROGRESS("进行中"),
    COMPLETED("已完成"),
    TIMEOUT("已超时"),
    ESCALATED("已升级");

    private String description;

    TaskStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
