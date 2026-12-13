package com.wise.practice.moneytransfer;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;
        import java.util.concurrent.*;
        import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class MoneyTransferServiceTest {

    private BigDecimal money(String value) {
        return new BigDecimal(value);
    }

    private Map<String, Account> createAccounts() {
        Map<String, Account> accounts = new HashMap<>();
        accounts.put("A", new Account("A", money("500")));
        accounts.put("B", new Account("B", money("200")));
        accounts.put("C", new Account("C", money("100")));
        return accounts;
    }

    private void assertBalance(
            Map<String, Account> accounts,
            String accountId,
            String expected) {

        assertEquals(
                0,
                accounts.get(accountId)
                        .getBalance()
                        .compareTo(money(expected))
        );
    }

    // TEST 1: Successful transfer
    @Test
    void shouldTransferMoneySuccessfully() {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        TransferRequest request = new TransferRequest(
                "key-1", "A", "B", money("100"));

        TransferResult result = service.transfer(request);

        assertEquals("SUCCESS", result.status());
        assertNotNull(result.transferId());

        assertBalance(accounts, "A", "400");
        assertBalance(accounts, "B", "300");
    }

    // TEST 2: Sequential idempotency
    @Test
    void shouldNotProcessSameTransferTwice() {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        TransferRequest request = new TransferRequest(
                "key-1", "A", "B", money("100"));

        TransferResult first = service.transfer(request);
        TransferResult second = service.transfer(request);

        assertEquals(first.transferId(), second.transferId());

        assertBalance(accounts, "A", "400");
        assertBalance(accounts, "B", "300");
    }

    // TEST 3: Same key, different amount
    @Test
    void shouldRejectIdempotencyKeyConflict() {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        service.transfer(new TransferRequest(
                "key-1", "A", "B", money("100")));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.transfer(new TransferRequest(
                        "key-1", "A", "B", money("200")))
        );


        assertBalance(accounts, "A", "400");
        assertBalance(accounts, "B", "300");
    }

    // TEST 4: Insufficient funds
    @Test
    void shouldRejectInsufficientFunds() {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.transfer(new TransferRequest(
                        "key-1", "A", "B", money("600")))
        );

        assertBalance(accounts, "A", "500");
        assertBalance(accounts, "B", "200");
    }

    // TEST 5: 20 concurrent duplicate requests
    @Test
    void shouldProcessConcurrentDuplicateOnlyOnce()
            throws Exception {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        int threadCount = 20;

        ExecutorService executor =
                Executors.newFixedThreadPool(threadCount);

        CountDownLatch readyLatch =
                new CountDownLatch(threadCount);

        CountDownLatch startLatch =
                new CountDownLatch(1);

        List<Future<TransferResult>> futures =
                new ArrayList<>();

        try {
            TransferRequest request = new TransferRequest(
                    "same-key", "A", "B", money("100"));

            for (int i = 0; i < threadCount; i++) {

                futures.add(executor.submit(() -> {

                    readyLatch.countDown();
                    startLatch.await();

                    return service.transfer(request);
                }));
            }

            assertTrue(
                    readyLatch.await(5, TimeUnit.SECONDS),
                    "Workers did not become ready"
            );

            startLatch.countDown();

            Set<String> transferIds = new HashSet<>();

            for (Future<TransferResult> future : futures) {

                TransferResult result =
                        future.get(5, TimeUnit.SECONDS);

                assertEquals("SUCCESS", result.status());

                transferIds.add(result.transferId());
            }

            // All 20 calls must return one transfer ID
            assertEquals(1, transferIds.size());

            // Money must move only once
            assertBalance(accounts, "A", "400");
            assertBalance(accounts, "B", "300");

        } finally {
            startLatch.countDown();
            executor.shutdownNow();
        }
    }

    // TEST 6: Concurrent withdrawals must not overdraw
    @Test
    void shouldPreventDoubleSpending()
            throws Exception {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        int threadCount = 10;

        ExecutorService executor =
                Executors.newFixedThreadPool(threadCount);

        CountDownLatch startLatch =
                new CountDownLatch(1);

        List<Future<Boolean>> futures =
                new ArrayList<>();

        try {
            for (int i = 0; i < threadCount; i++) {

                final int index = i;

                futures.add(executor.submit(() -> {

                    startLatch.await();

                    TransferRequest request =
                            new TransferRequest(
                                    "key-" + index,
                                    "A",
                                    "B",
                                    money("100")
                            );

                    try {
                        service.transfer(request);
                        return true;

                    } catch (IllegalArgumentException ex) {
                        if (!"Insufficient Balance"
                                .equals(ex.getMessage())) {
                            throw ex;
                        }
                        return false;
                    }
                }));
            }

            startLatch.countDown();

            int successCount = 0;

            for (Future<Boolean> future : futures) {
                if (future.get(5, TimeUnit.SECONDS)) {
                    successCount++;
                }
            }

            // Account A has 500, so only five
            // transfers of 100 can succeed.
            assertEquals(5, successCount);

            assertBalance(accounts, "A", "0");
            assertBalance(accounts, "B", "700");

        } finally {
            startLatch.countDown();
            executor.shutdownNow();
        }
    }

    // TEST 7: Opposite direction, no deadlock
    @Test
    void shouldAvoidDeadlockForOppositeTransfers()
            throws Exception {

        Map<String, Account> accounts = createAccounts();
        MoneyTransferService service =
                new MoneyTransferService(accounts);

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        CountDownLatch startLatch =
                new CountDownLatch(1);

        try {
            Future<TransferResult> first =
                    executor.submit(() -> {

                        startLatch.await();

                        return service.transfer(
                                new TransferRequest(
                                        "key-1",
                                        "A", "B",
                                        money("100")
                                ));
                    });

            Future<TransferResult> second =
                    executor.submit(() -> {

                        startLatch.await();

                        return service.transfer(
                                new TransferRequest(
                                        "key-2",
                                        "B", "A",
                                        money("50")
                                ));
                    });

            startLatch.countDown();

            assertEquals(
                    "SUCCESS",
                    first.get(5, TimeUnit.SECONDS).status()
            );

            assertEquals(
                    "SUCCESS",
                    second.get(5, TimeUnit.SECONDS).status()
            );

            assertBalance(accounts, "A", "450");
            assertBalance(accounts, "B", "250");

        } finally {
            startLatch.countDown();
            executor.shutdownNow();
        }
    }
}
