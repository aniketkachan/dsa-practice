package com.citi.p1;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FXReconciliation {

    /* Problem 8 — FX Reconciliation
    *Expected result: Trade ID | Status
    * Trade ID	Status	Explanation
T1	MATCHED	Same currency and amount
T2	AMOUNT_MISMATCH	Internal 2000, Bank 2100
T3	MISSING_IN_BANK	Internal trade not found in bank
T4	MATCHED	Same currency and amount
T5	MISSING_INTERNAL
*
*
*
* Expected reconciliation result
Trade ID	Status	Explanation
T1	MATCHED	Same currency and amount
T2	AMOUNT_MISMATCH	Internal 2000, Bank 2100
T3	MISSING_IN_BANK	Internal trade not found in bank
T4	MATCHED	Same currency and amount
T5	MISSING_INTERNAL	Bank trade not found internally
     */
    public Map<String, String> reconcile(
            List<Trade> internalTrades,
            List<Trade> bankTrades) {

        Map<String, Trade> internalMap;
        Map<String, Trade> bankMap;
        internalMap = internalTrades.stream().collect(Collectors.toMap(Trade::tradeId, e -> e, (existing, incoming) -> existing ));
        bankMap = bankTrades.stream().collect(Collectors.toMap ( Trade::tradeId, e -> e)  );

        Map<String, String> result = new HashMap<>();
        for (Map.Entry<String, Trade> internalEntry :  internalMap.entrySet()){
            String internalTradeId = internalEntry.getKey();
            if (!bankMap.containsKey(internalTradeId)){
                result.put(internalTradeId, "MISSING_IN_BANK");
            }else {
                Trade bankTrade = bankMap.get(internalTradeId);
                // If different, put CURRENCY_MISMATCH.
                if (!bankTrade.currency().equals(internalEntry.getValue().currency())){
                    result.put(internalTradeId, "CURRENCY_MISMATCH");
                }else if (bankTrade.amount().compareTo(internalEntry.getValue().amount()) != 0){
                    // If different, put AMOUNT_MISMATCH.
                    result.put(internalTradeId, "AMOUNT_MISMATCH");
                }else {
                    result.put(internalTradeId, "MATCHED");
                }
            }
        }
        for (Map.Entry<String, Trade> bankEntry :  bankMap.entrySet()){
            String bankTradeId = bankEntry.getKey();
            if (!internalMap.containsKey(bankTradeId)){
                result.put(bankTradeId, "MISSING_INTERNAL");
            }
        }

        //To find duplicate
        Map<String, List<Trade>> tradesById = bankTrades.stream()
                .collect(Collectors.groupingBy(Trade::tradeId));

        Set<String> duplicateIds = tradesById.entrySet().stream()
                .filter(entry -> entry.getValue().size() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());

        return result;
    }

    public static void main(String[] args){
        FXReconciliation recon = new FXReconciliation();
        List<Trade> internalTrades = List.of(
                new Trade("T1", "GBP", new BigDecimal("1000")),
                new Trade("T2", "USD", new BigDecimal("2000")),
                new Trade("T3", "EUR", new BigDecimal("1500")),
                new Trade("T4", "GBP", new BigDecimal("500"))
        );
        List<Trade> bankTrades = List.of(
                new Trade("T1", "GBP", new BigDecimal("1000")),
                new Trade("T2", "USD", new BigDecimal("2100")),
                new Trade("T4", "GBP", new BigDecimal("500")),
                new Trade("T5", "EUR", new BigDecimal("700"))
        );
        System.out.println("Final Result : "+recon.reconcile(internalTrades, bankTrades));;
    }
}

record Trade(
        String tradeId,
        String currency,
        BigDecimal amount
) {}
