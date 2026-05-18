package com.minesafety.enums;

public enum RiskLevel {
    LOW("低风险", 1),
    MEDIUM("中风险", 2),
    HIGH("高风险", 3),
    SEVERE("严重风险", 4);

    private String description;
    private int level;

    RiskLevel(String description, int level) {
        this.description = description;
        this.level = level;
    }

    public String getDescription() {
        return description;
    }

    public int getLevel() {
        return level;
    }
}
