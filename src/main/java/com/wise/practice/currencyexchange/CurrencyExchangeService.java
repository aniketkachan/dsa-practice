package com.wise.practice.currencyexchange;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

public class CurrencyExchangeService {

    private final ExchangeRateProvider rateProvider;
    private final ConcurrentHashMap<String, CachedRate> rateCache =
            new ConcurrentHashMap<>() ;

    public CurrencyExchangeService(
            ExchangeRateProvider rateProvider) {
        this.rateProvider = rateProvider;
    }

    public BigDecimal convert(
            BigDecimal amount,
            String fromCurrency,
            String toCurrency) throws Exception {

        // Step 1: Validate input
        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Amount must be zero or positive");
        }

        if (fromCurrency == null || fromCurrency.isBlank()
                || toCurrency == null || toCurrency.isBlank()) {
            throw new IllegalArgumentException(
                    "Currency codes cannot be null or blank");
        }

        // Step 2: Normalise currency codes
        fromCurrency = fromCurrency.trim().toUpperCase(Locale.ROOT);
        toCurrency = toCurrency.trim().toUpperCase(Locale.ROOT);

        // Step 3: Same currency conversion
        if (fromCurrency.equals(toCurrency)){
            return amount;
        }

        // Step 4: Get exchange rate
        BigDecimal rate = getRate(fromCurrency, toCurrency);

        // Step 6: Convert amount
        return amount.multiply(rate);
    }

    private BigDecimal getRate(String fromCurrency, String toCurrency) throws Exception {

        String key = fromCurrency +":"+ toCurrency;

        CachedRate cachedRate = rateCache.compute(key, (currencyPair, existingRate) -> {

            long now = System.currentTimeMillis();

            // 1. Return cached rate if still valid
            if (existingRate != null
                && now < existingRate.expiryTimeMillis){
                return existingRate;
            }

            // 2. Cache missing or expired:
            // fetch a fresh exchange rate
            BigDecimal rate;

            try {
                rate = this.rateProvider.getRate(fromCurrency, toCurrency);
            } catch (Exception e) {
                throw new RateFetchException("Failed to fetch exchange rate.",e);
            }

            // 3. Validate the rates
            if (rate == null || rate.compareTo(BigDecimal.ZERO) <=0){
                throw new IllegalStateException("Exchange rate is unavailable or invalid.");
            }

            // 4. Cached new rate for 60 seconds
            long expiryTimeMillis = System.currentTimeMillis() + 10;
            return new CachedRate(rate, expiryTimeMillis);
        });
        return cachedRate.rate;
    }

    public static class RateFetchException extends RuntimeException {

        RateFetchException(String message, Throwable cause) {
            super(message, cause);
        }
    }


    private static class CachedRate {

        private final BigDecimal rate;
        private final long expiryTimeMillis;

        public CachedRate(BigDecimal rate, long expiryTimeMillis) {
            this.rate = rate;
            this.expiryTimeMillis = expiryTimeMillis;
        }
    }
}


