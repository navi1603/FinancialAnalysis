package com.skillbox.model;

import com.skillbox.enums.AccountTypes;
import lombok.Data;

@Data
public class Account {
        private long id;
        private AccountTypes accountType;
        private User userId;


    public Account(long id, AccountTypes accountType) {
        this.id = id;
        this.accountType = accountType;
    }
}
