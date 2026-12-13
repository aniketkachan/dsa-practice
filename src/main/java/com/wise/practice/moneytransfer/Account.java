package com.wise.practice.moneytransfer;

import java.math.BigDecimal;

public class Account {


        private final String accountId;
        private BigDecimal balance;

        public Account(String accountId, BigDecimal balance) {
            this.accountId = accountId;
            this.balance = balance;
        }

        public String getAccountId() {
            return accountId;
        }

        public BigDecimal getBalance() {
            return balance;
        }

        public void debit(BigDecimal amount) {
            balance = balance.subtract(amount);
        }

        public void credit(BigDecimal amount) {
            balance = balance.add(amount);
        }

}
