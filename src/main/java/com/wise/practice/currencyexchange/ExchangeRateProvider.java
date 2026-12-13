package com.wise.practice.currencyexchange;

import java.math.BigDecimal;

public interface ExchangeRateProvider {
    BigDecimal getRate(
            String fromCurrency,
            String toCurrency
    ) throws Exception;
}
