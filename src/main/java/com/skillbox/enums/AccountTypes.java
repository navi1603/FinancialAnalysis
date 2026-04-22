package com.skillbox.enums;

public enum AccountTypes {
    CURRENT(0),
    SAVING(1),
    CREDIT(2);

    private final int code;
    AccountTypes(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static AccountTypes valueOfIgnoreCode(String name) {
        return valueOf(name.toUpperCase());
    }
}
