package com.skillbox.model;

import com.skillbox.enums.TransactionType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Transaction {
    private Account accountId;
    private long id;
    private LocalDateTime date;
    private String description;
    private double amount;
    private TransactionType transactionType;


}
