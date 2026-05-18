package com.minesafety.enums;

public enum DangerStatus {
    SUBMITTED("已提交"),
    RECTIFYING("整改中"),
    RECHECKING("复查中"),
    CLOSED("已关闭"),
    REJECTED("已驳回");

    private String description;

    DangerStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
