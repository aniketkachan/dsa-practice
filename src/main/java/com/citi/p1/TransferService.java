package com.citi.p1;


import java.math.BigDecimal;
import java.util.Map;

public class TransferService {

    private final Map<String, Account> accounts;

    public TransferService(Map<String, Account> accounts) {
        this.accounts = accounts;
    }

    public boolean transfer(
            String fromId,
            String toId,
            BigDecimal amount) {

        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        if (from.getBalance().compareTo(amount) >= 0) {
            from.debit(amount);
            to.credit(amount);
            return true;
        }

        return false;
    }

    public void transfer(Account from, Account to,
                         BigDecimal amount) {

        Account first = from.getAccountId().compareTo(to.getAccountId()) > 0 ? from : to;
        Account second = from.getAccountId().compareTo(to.getAccountId()) > 0 ?  to : from;

        synchronized (first) {
            synchronized (second) {
                from.debit(amount);
                to.credit(amount);
            }
        }
    }

}
