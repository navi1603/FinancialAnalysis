package com.skillbox.model;

import com.skillbox.enums.AccountTypes;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Account {
        private long id;
        private AccountTypes accountType;
        private long userId;

        public Account(long id, AccountTypes accountType) {
                this.id = id;
                this.accountType = accountType;
        }

        public Account(long id, AccountTypes accountType, long userId) {
                this.id = id;
                this.accountType = accountType;
                this.userId = userId;
        }
}
