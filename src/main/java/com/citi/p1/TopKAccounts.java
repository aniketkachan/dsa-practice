package com.citi.p1;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class TopKAccounts {

    /*
    Problem 7 — Top K Accounts by Transaction Volume
    You're developing a payment analytics service for Citi.
Given a list of transactions, identify the top K accounts by total transaction amount.
Input
List<Transaction> transactions = List.of(
    new Transaction("ACC1", new BigDecimal("100")),
    new Transaction("ACC2", new BigDecimal("300")),
    new Transaction("ACC1", new BigDecimal("200")),
    new Transaction("ACC3", new BigDecimal("500")),
    new Transaction("ACC2", new BigDecimal("100")),
    new Transaction("ACC4", new BigDecimal("50"))
);

int k = 2;
Expected result
Rank	Account	Total amount
1	ACC3	500
2	ACC2	400
Requirements:
- Aggregate transaction amounts per account using BigDecimal.
- Return the top K account IDs, ordered from highest to lowest total.
- Assume account IDs and amounts are non-null and amounts are non-negative.
- Assume k >= 1; if fewer than K accounts exist, return all of them.
- If totals tie, sort account IDs alphabetically.
- Aim for O(N + A log K) time, where N is the number of transactions and A is the number of unique accounts.
     */

    public List<String> topKAccounts(
            List<Transaction> transactions,
            int k) {

        // Step 1: Aggregate total amount per account
        Map<String, BigDecimal> accountTotals = new HashMap<>();
        accountTotals = transactions.stream().collect(
                    Collectors.groupingBy(Transaction::accountId,  Collectors.reducing(BigDecimal.ZERO, Transaction::amount, BigDecimal::add) )
                    );

        // Step 2: Create a min-heap
        PriorityQueue<Map.Entry<String, BigDecimal>> minHeap = new PriorityQueue<>(
                (a, b) -> {
                    int compare = a.getValue().compareTo(b.getValue());

                    if (compare != 0 ){
                        return compare;
                    }

                    //// Reverse alphabetical order for ties
                    return b.getKey().compareTo(a.getKey());
                }
        );

        // Step 3: Keep only K largest accounts
        for ( Map.Entry<String, BigDecimal> stringBigDecimalEntry: accountTotals.entrySet() ) {

            minHeap.offer(stringBigDecimalEntry);
            //minHeap.add(stringBigDecimalEntry);
            if (minHeap.size() > k){
                minHeap.poll();
            }
        }

        // Step 4: Extract the results
        List<Map.Entry<String, BigDecimal>> topEntries = new ArrayList<>(minHeap);

        // Step 5: Sort highest amount first
        topEntries.sort( (a, b) -> {
            int comapre = b.getValue().compareTo(a.getValue());
            if (comapre != 0){
                return comapre;
            }
            return a.getKey().compareTo(b.getKey());
        } );

        return topEntries.stream().map(Map.Entry::getKey).toList();
    }

    public static void main (String[] args){
        TopKAccounts topk = new TopKAccounts();
        List<Transaction> transactions = List.of(
                new Transaction("ACC1", new BigDecimal("100")),
                new Transaction("ACC2", new BigDecimal("300")),
                new Transaction("ACC1", new BigDecimal("200")),
                new Transaction("ACC3", new BigDecimal("500")),
                new Transaction("ACC2", new BigDecimal("100")),
                new Transaction("ACC4", new BigDecimal("50"))
        );
        System.out.println("Result :"+ topk.topKAccounts(transactions, 2));;
    }


}
record Transaction(
        String accountId,
        BigDecimal amount
) {}
