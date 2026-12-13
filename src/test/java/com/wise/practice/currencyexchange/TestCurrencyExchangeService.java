package com.wise.practice.currencyexchange;

import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.concurrent.Executors.newFixedThreadPool;
import static org.junit.jupiter.api.Assertions.assertEquals;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestCurrencyExchangeService {

    AtomicInteger calls;
    ExchangeRateProvider provider;

    @BeforeEach
    public  void setUp(){
        calls = new AtomicInteger();

        provider = ( from, to) -> {
            calls.incrementAndGet();
            return new BigDecimal("0.87");
        };
    }


    @Test
    public void testConverter() throws Exception{

        CurrencyExchangeService exchangeService = new CurrencyExchangeService(provider);
        exchangeService.convert(new BigDecimal("100"), "GBP", "EUR");
        exchangeService.convert(new BigDecimal("87"), "GBP", "EUR");

        assertEquals(1, calls.get());
    }

    @Test
    public void testExpiredRate() throws  Exception{

        calls.set(0);
        CurrencyExchangeService exchangeService = new CurrencyExchangeService(provider);
        exchangeService.convert(new BigDecimal("100"), "GBP", "EUR");

        Thread.sleep(61 * 1000);

        exchangeService.convert(new BigDecimal("87"), "GBP", "EUR");

        assertEquals(2, calls.get());
    }

    @Test
    void shouldFetchRatesOnlyOnceforConcurrentRequests (){

        AtomicInteger providerCalls = new AtomicInteger();
        ExchangeRateProvider provider = (from, to) -> {
            providerCalls.incrementAndGet();

            // Simulate a slow external provider
            Thread.sleep(100);

            return new BigDecimal("0.87");
        };

        CurrencyExchangeService service =
                new CurrencyExchangeService(provider);

        int threadCnt = 20;
        ExecutorService executor = newFixedThreadPool(threadCnt);
        CountDownLatch startLatch = new CountDownLatch(1);
        List<Future<BigDecimal>> futures = new ArrayList<>();
        try  {
            for (int i =0; i< threadCnt; i++){

                futures.add( executor.submit( () -> {
                    startLatch.await();

                    return service.convert(new BigDecimal(100), "EUR", "GBP");
                } ) );
            }

            // Release all threads together
            startLatch.countDown();;

            for (Future<BigDecimal> future: futures){

                BigDecimal result = future.get();
                assertEquals(0, result.compareTo(new BigDecimal("87.00")));
            }

            // Only one external provider call
            assertEquals(1, providerCalls.get());

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            executor.shutdown();
        }

    }

}
