package com.skillbox.model;

import lombok.Data;
import java.util.List;

@Data
public class User {

    private static long id;
    private String name;
    List<Account> accounts;

    public User(long id, String name) {
        this.id = id;
        this.name = name;
    }

}
