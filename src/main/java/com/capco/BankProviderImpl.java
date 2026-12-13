package com.capco;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class BankProviderImpl {

    private BankProvider bankA;
    private BankProvider bankB;

    private ExecutorService executor;

    public BigDecimal getBestRate(String currencyPair) {

        CompletableFuture<BigDecimal> bankAComletableFuture = CompletableFuture.supplyAsync(
                () -> bankA.getRate(currencyPair),
                executor
        ).orTimeout(3, TimeUnit.SECONDS).exceptionally( ex -> null);

        CompletableFuture<BigDecimal> bankBCompletableFuture = CompletableFuture.supplyAsync(
                () -> bankB.getRate(currencyPair),
                executor
        ).orTimeout(3, TimeUnit.SECONDS).exceptionally( ex -> null);


        return bankAComletableFuture.thenCombine(bankBCompletableFuture, (a, b) -> {

            if (a == null && b == null){
                throw new IllegalStateException("Both Provider Failed");
            }
            if (a == null){
                return b;
            }
            if (b == null){
                return a;
            }
            return  a.max(b);
        }).join();
    }
}

interface BankProvider {
    BigDecimal getRate(String currencyPair);
}