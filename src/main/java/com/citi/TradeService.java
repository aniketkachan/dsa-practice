package com.citi;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.*;

public class TradeService {

    public BigDecimal calculateTotal(
            List<Trade> trades, String currency) {

        return trades.stream()
                .filter(t -> Objects.equals(t.currency(), currency) )
                .map(Trade::amount)
                .reduce(BigDecimal.ZERO,
                        BigDecimal::add);
    }

    public Map<String, BigDecimal> getTotals(
            List<Trade> trades) {

        return trades.stream()
                .collect(Collectors.toMap(
                        Trade::currency,
                        Trade::amount, (a, b) -> a.add(b)
                ));
    }

    public Map<String, BigDecimal> getAvgAmtPerCurrency(
            List<Trade> trades) {

        Map<String, BigDecimal> result = new HashMap<>();
        Map<String, List<Trade>> group = trades.stream().collect(Collectors.groupingBy(Trade::currency));

        Set<String> currencySet = group.keySet();
        for (String currency: currencySet){
            List<BigDecimal> amounts = group.get(currency).stream().map( t -> t.amount()).toList();
            Optional<BigDecimal> total = amounts.stream().reduce( (a, b) -> a.add(b));
            total.ifPresent(bigDecimal -> result.put(currency, bigDecimal.divide(new BigDecimal(amounts.size()), 2, RoundingMode.HALF_UP)));
        }
        return result;
    }

    public static void main (String args[]){

//        Tasks:
//        1. Identify potential problems in calculateTotal() and getTotals().
//        2. Fix the implementation.
//        3. Add a method that calculates the average amount per currency.
//        4. Explain the time and space complexity.
//        5. Describe the unit tests you would write.
       // Trade trade = new Trade("t1", "GBP", new BigDecimal("100") );


        List<String> currencies = Arrays.asList(
                "GBP", "USD", "EUR", "GBP", "USD"
        );

        Map<String, Integer> result = currencies.stream()
                .collect(Collectors.toMap(
                        currency -> currency,
                        currency -> 1, (a, b) -> a +b
                ));

        System.out.println(result);

    }

    public Map<String, BigDecimal> getCompletedTotals(
            List<Trade> trades) {

        return trades.stream()
                .filter(t -> Objects.equals(t.status(), "COMPLETED") )
                .collect(Collectors.toMap(
                        Trade::currency,
                        Trade::amount,
                        (a , b) -> a.add(b)
                ));

    }



    public List<Trade> getEligibleTrades(
            List<Trade> trades) {

        return trades.stream()
                .filter( t -> t.currency()!= null && !t.currency().isEmpty()
                        && t.amount().compareTo(BigDecimal.ZERO) > 0
                        && Objects.equals(t.status(),  "COMPLETED"))
                .toList();

    }

}

record Trade(
        String id,
        String currency,
        BigDecimal amount, String status
) {}
