package com.skillbox.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Client {

    private long id;
    private String name;
    private List<Account> accounts;

    public Client(long id, String name) {
        this.id = id;
        this.name = name;
        accounts = new ArrayList<>();
    }

}
