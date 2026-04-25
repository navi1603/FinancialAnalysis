package com.skillbox.enums;

public enum Frequency{
    HOURLY("hourly"),
    DAILY("daily"),
    WEEKLY("weekly"),
    BIWEEKLY("biweekly"),
    MONTHLY("monthly"),
    YEARLY("yearly");

    private final String name;
    Frequency(String name) {
        this.name = name;
    }
    public static Frequency valueOfIgnoreCode(String name) {
        return valueOf(name.toUpperCase());
    }

    public String getName() {
        return name;
    }
}
