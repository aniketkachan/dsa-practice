package com.wise.practice.moneytransfer;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class MoneyTransferService {

    private final Map<String, Account> accounts;
    private final ConcurrentHashMap<String, ProcessedTransfer> processedTransfers;
    private final ConcurrentHashMap<String, ReentrantLock> accountLocks =
            new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, ReentrantLock> idempotencyKeyLocks =
            new ConcurrentHashMap<>();

    public MoneyTransferService(Map<String, Account> accounts) {
        this.accounts = accounts;
        this.processedTransfers = new ConcurrentHashMap<>();
    }

    public TransferResult transfer(TransferRequest request) {

        // 1. Basic validation
        valisateRequest(request);

        String fromAccountId = request.fromAccountId();
        String toAccountId = request.toAccountId();

        String idempotencyKey = request.idempotencyKey();
        ReentrantLock idempotencyLock = idempotencyKeyLocks.computeIfAbsent(idempotencyKey, (id -> new ReentrantLock()));

        idempotencyLock.lock();
        try{
            // 2. Check whether this request was processed before
            ProcessedTransfer processedTransfer = processedTransfers.get(idempotencyKey);
            if (processedTransfer != null){
                TransferRequest previousRequest = processedTransfer.transferRequest();
                if ( !(previousRequest.fromAccountId().equals(request.fromAccountId())
                        && previousRequest.toAccountId().equals(request.toAccountId())
                        && previousRequest.amount().compareTo(request.amount()) == 0 ) ){
                    throw new IllegalArgumentException(
                            "Idempotency key already used for another transfer");
                }

                return processedTransfer.transferResult();
            }

            String firstId = fromAccountId.compareTo(toAccountId) < 0 ? fromAccountId : toAccountId;
            String secondId = fromAccountId.compareTo(toAccountId) < 0 ? toAccountId : fromAccountId;

            ReentrantLock firstLock = accountLocks.computeIfAbsent(firstId, ( id -> new ReentrantLock() ));
            ReentrantLock secondLock = accountLocks.computeIfAbsent( secondId, ( id -> new ReentrantLock() ));

            firstLock.lock();
            try{
                secondLock.lock();
                try{


                    // 3. debit and credit
                    Account fromAccount = accounts.get(request.fromAccountId());
                    Account toAccount = accounts.get(request.toAccountId());

                    if (fromAccount.getBalance().compareTo(request.amount()) < 0){
                        throw new IllegalArgumentException("Insufficient Balance");
                    }
                    fromAccount.debit(request.amount());
                    toAccount.credit(request.amount());


                    TransferResult result = new TransferResult(UUID.randomUUID().toString(), "SUCCESS", "Money sent successfully.");
                    processedTransfers.put(idempotencyKey, new ProcessedTransfer( request, result));
                    return result;

                }finally {
                    secondLock.unlock();
                }
            }finally {
                firstLock.unlock();
            }
        }finally {
            idempotencyLock.unlock();
        }
    }

    private void valisateRequest(TransferRequest request) {
        if (request ==null){
            throw new IllegalArgumentException("Invalid Request");
        }
        String idempotencyKey = request.idempotencyKey();
        String fromAccountId = request.fromAccountId();
        String toAccountId = request.toAccountId();
        BigDecimal amount = request.amount();

        if (idempotencyKey == null
                || idempotencyKey.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid Request");
        }
        if (fromAccountId == null
                || toAccountId == null
                || fromAccountId.trim().isEmpty()
                || toAccountId.trim().isEmpty()
                || fromAccountId.equals(toAccountId) ){
            throw new IllegalArgumentException("Invalid from/to Account id in request.");
        }
        Account fromAccount = accounts.get(fromAccountId);
        Account toAccount = accounts.get(toAccountId);
        if ( fromAccount == null
                ||  toAccount== null){
            throw new IllegalArgumentException("Invalid Accounts, does not exist.");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <=0 ){
            throw new IllegalArgumentException("Invalid Amount, should be greater than 0");
        }
    }

}
