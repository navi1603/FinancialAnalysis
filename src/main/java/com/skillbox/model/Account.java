package com.skillbox.model;

import com.skillbox.enums.AccountTypes;

public record Account(long id, AccountTypes accountType, User user) {

    public Account(long id, AccountTypes accountType) {
        this(id, accountType, null);
    }
}
