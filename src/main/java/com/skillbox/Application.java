package com.skillbox;

import com.skillbox.enums.AccountTypes;
import com.skillbox.model.Account;
import com.skillbox.model.User;

public class Application {

    static void main(String[] args) {
        if(args.length < 3) {
            throw new IllegalArgumentException("Необходимо указать имена " +
                    "файлов для входных данных аккаунтов и транзакций, а также для выходного файла.");
        }
        String accountFilename = args[0];
        String transactionFilename = args[1];
        String outputFilename = args[2];

        Account account = new Account(1, AccountTypes.CURRENT, new User(1, "ivan"));
    }
}
