package com.skillbox;

import com.skillbox.enums.AccountTypes;
import com.skillbox.enums.Frequency;
import com.skillbox.enums.TransactionType;
import com.skillbox.model.*;


public class Application {

    public static void main(String[] args) {
        /*if(args.length < 3) {
            throw new IllegalArgumentException("Необходимо указать имена " +
                    "файлов для входных данных аккаунтов и транзакций, а также для выходного файла.");
        }
        String accountFilename = args[0];
        String transactionFilename = args[1];
        String outputFilename = args[2];*/

        Account account = new Account(1, AccountTypes.CURRENT);
        account.setUserId(22323);

        Transaction transaction = new Transaction();
        transaction.setAccountId(account);
        transaction.setId(1);
        Recurrent recurrent = new Recurrent(Frequency.BIWEEKLY, 2);
        TransactionType.RECURRENT.setFields(recurrent);
        transaction.setTransactionType(TransactionType.RECURRENT);


    }
}
