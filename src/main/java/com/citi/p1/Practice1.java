package com.citi.p1;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class Practice1 {


    /*
    Problem statement
You're developing an FX payment processing service at Citi.
The service receives raw transaction logs in CSV format:
txId,accountId,currency,amount,timestamp,status
List<String> logs = List.of(
    "TX1,A1,GBP,100.50,1000,COMPLETED",
    "TX2,A2,USD,200.00,1001,COMPLETED",
    "TX3,A1,GBP,50.25,1002,COMPLETED",
    "TX4,A3,EUR,300.00,1003,FAILED",
    "TX5,A2,USD,75.50,1004,COMPLETED",
    "TX6,A1,GBP,-20.00,1005,COMPLETED",
    "INVALID_RECORD",
    "TX7,A3,EUR,125.00,1006,PENDING"
);

Requirements
Implement a method that:
1. Processes only transactions with status COMPLETED.
2. Ignores malformed records (incorrect number of CSV fields).
3. Ignores transactions with invalid amounts or amounts less than or equal to zero.
4. Groups valid transactions by currency.
5. Calculates the total transaction amount per currency using BigDecimal.

Expected output
{
    "GBP" = 150.75,
    "USD" = 275.50
}

     */
    public Map<String, BigDecimal> aggregateTransactions(
            List<String> logs) {

        Map<String, BigDecimal> transactionLogMap = new HashMap<>();
        List<Transaction> parsedTransactionLogs = new ArrayList<>();

        Transaction transaction;
        for (String logStr : logs){

            String[] logArray = logStr.split(",", -1);
            if (logArray.length != 6  ){
                continue;            }
            BigDecimal amount;
            try{
                amount = new BigDecimal(logArray[3]);
            }catch (NumberFormatException nfe){
                amount = BigDecimal.ZERO;
            }
            String currency = logArray[2];
            if ( amount.compareTo(BigDecimal.ZERO) <=0
                    || !(Objects.equals(logArray[5], "COMPLETED"))
                    || currency.isBlank()){
                continue;
            }

            /*List<Transaction> transactions = transactionLogMap.get(currency);
            if (transactions == null){
                transactions = new ArrayList<>();
            }*/
            //transaction = new Transaction(logArray[0], logArray[1], currency, amount, Long.valueOf(logArray[4]), logArray[5]);
            //transactions.add(transaction);
            //transactionLogMap.put(currency, transactions);
            //parsedTransactionLogs.add(transaction);

            transactionLogMap.merge(currency, amount, (a, b) -> a.add(b));
        }

        /*transactionLogMap = parsedTransactionLogs.stream().collect(
                Collectors.groupingBy(
                        Transaction::currency, Collectors.reducing(BigDecimal.ZERO, Transaction::amount, BigDecimal::add)
                    )
                );*/

        return transactionLogMap;
    }

    /*
    Problem statement
A payment system receives transaction events. Due to network retries, the same transaction ID may appear multiple times.
A transaction is considered a duplicate when the same transaction ID appears again within five seconds of an earlier occurrence.

Input -
List<String> logs = List.of(
    "TX1,1000",
    "TX2,1001",
    "TX1,1003",
    "TX3,1004",
    "TX2,1010",
    "TX1,1020",
    "TX3,1008"
);
Each record contains transactionId,timestamp, where the timestamp is in seconds.
Expected Output -
[TX1, TX3]
     */

    public Set<String> findDuplicateTransactions(
            List<String> logs) {
        Set<String>  duplicateTransactions = new HashSet<>();
        Map<String, List<Long>> logMap = new HashMap<>();
        List<Long> timestamps;
        for (String log: logs){

            String[] logArray = log.split(",", -1);
            if (logArray.length != 2){continue;}
            String id = logArray[0];
            if (id.isBlank() || logArray[1].isBlank()){
                continue;
            }
            long timestamp;
            try {
                timestamp = Long.parseLong(logArray[1]);
            }catch (NumberFormatException nfe){
                continue;
            }
            logMap.computeIfAbsent(id, a -> new ArrayList<>()).add(timestamp);
            /*timestamps = logMap.get(id);
            if (timestamps == null || timestamps.isEmpty()){
                timestamps = new ArrayList<>();
            }
            timestamps.add(timestamp);
            logMap.put(id, timestamps);*/
        }
        //remove duplicates
        Set<Map.Entry<String, List<Long>>> entries = logMap.entrySet();
        for (Map.Entry<String, List<Long>> entry: entries){
            String key = entry.getKey();
            List<Long> values = entry.getValue();
            Collections.sort(values);
            for (int i = 1; i< values.size(); i++){
                if (values.get(i)-values.get(i-1) <= 5){
                    duplicateTransactions.add(key);
                    break;
                }
            }
        }
        return duplicateTransactions;
    }


    public Set<String> findDuplicateTransactionsWithOn(
            List<String> logs) {

        Map<String, Set<Long>> timestampsById = new HashMap<>();
        Set<String> duplicates = new HashSet<>();

        for (String log : logs) {

            String[] fields = log.split(",", -1);

            if (fields.length != 2 || fields[0].isBlank()) {
                continue;
            }

            String id = fields[0].trim();
            long timestamp;

            try {
                timestamp = Long.parseLong(fields[1].trim());
            } catch (NumberFormatException e) {
                continue;
            }

            Set<Long> timestamps =
                    timestampsById.computeIfAbsent(
                            id, k -> new HashSet<>());

            for (int offset = -5; offset <= 5; offset++) {
                // Avoid overflow near Long.MIN_VALUE/MAX_VALUE
                if (offset < 0 && timestamp < Long.MIN_VALUE - offset
                        || offset > 0 && timestamp > Long.MAX_VALUE - offset) {
                    continue;
                }

                if (timestamps.contains(timestamp + offset)) {
                    duplicates.add(id);
                    break;
                }
            }

            timestamps.add(timestamp);
        }

        return duplicates;
    }

    /*
    Access Logs and Sliding Window
    Problem statement
A bank wants to detect suspicious access to a secure room.
Find employees who entered the room at least 3 times within any 60-minute window.
Example input -
List<String> logs = List.of(
    "Alice,10",
    "Bob,15",
    "Alice,30",
    "Charlie,20",
    "Alice,65",
    "Bob,40",
    "Bob,90",
    "Charlie,50",
    "Charlie,100",
    "David,10",
    "David,100"
);
Expected output
[Alice]
Requirements
- Ignore malformed records and invalid timestamps.
- Group timestamps by employee.
- Sort timestamps for each employee.
- Use a sliding window or two-pointer approach.
- A window of exactly 60 minutes qualifies.
- Return each qualifying employee only once.

     */

    public Set<String> findSuspiciousEmployees(
            List<String> logs) {

        HashMap<String, List<Integer>> employeeInTime = new HashMap<>();
        Set<String> result = new HashSet<>();

        for  (String log: logs){
            String[] logArray = log.split(",", -1);

            if (logArray.length != 2 || logArray[0].isBlank() || logArray[1].isBlank()){
                continue;
            }
            Integer timestamp;
            try{
                timestamp = Integer.valueOf(logArray[1]);
            }catch (NumberFormatException nfe){
                continue;
            }
            employeeInTime.computeIfAbsent(logArray[0], k -> new ArrayList<>()).add(timestamp);
        }

        Set<Map.Entry<String, List<Integer>>> entries = employeeInTime.entrySet();
        for (Map.Entry<String, List<Integer>> entry : entries){
            String name = entry.getKey();
            List<Integer> timestamps = entry.getValue();
            Collections.sort(timestamps);
            int left = 0;
            for (int right = 0; right < timestamps.size(); right++){

                while (timestamps.get(right) - timestamps.get(left) > 60){
                    left ++;
                }
                int count = right - left + 1;
                if (count >=3){
                    result.add(name);
                    break;
                }
            }
        }

        return result;
    }

    /*
    Problem 4 — Payment Rate Limiter
    Now we'll apply your sliding-window knowledge to a more realistic payment-processing problem.
    Scenario
    Citi wants to limit each customer to 3 payment requests within any rolling 60-second window.

    Rules
- Each customer has an independent rate limit.
- The first 3 requests within a 60-second window are allowed.
- The 4th request within the same window is rejected.
- Rejected requests do not count toward the limit.
- A request exactly 60 seconds after an earlier request is outside that earlier request's window.
- Assume timestamps arrive in nondecreasing order for each customer.
- For now, assume single-threaded execution.

     */
    ConcurrentHashMap<String, Deque<Long>> requests = new ConcurrentHashMap<>();
    long windowSeconds = 60;
    int maxRequests = 3;

    public boolean allowRequest(String customerId, long timestamp) {

        Deque<Long> timestamps = requests.computeIfAbsent(
                customerId, k -> new ArrayDeque<>()
        );

        while (!timestamps.isEmpty()
                && timestamp - timestamps.peekFirst() >= windowSeconds) {
            timestamps.pollFirst();
        }

        // TODO 1: Check whether the rate limit has been reached
        if (timestamps.size() >= maxRequests){
            return  false;
        }

        // TODO 2: If allowed, add the timestamp to the queue
        timestamps.addLast(timestamp);

        // TODO 3: Return true or false
        return true;
    }

    /*
    Problem 5 — Payment Dependency Graph
    A payment processing system executes several steps. Some steps depend on others completing first.
    Example -
    VALIDATE → FX_RATE → EXECUTE → SETTLE
                 ↘
                  AUDIT

List<List<String>> dependencies = List.of(
    List.of("VALIDATE", "FX_RATE"),
    List.of("FX_RATE", "EXECUTE"),
    List.of("EXECUTE", "SETTLE"),
    List.of("FX_RATE", "AUDIT")
);
Task 1 — Find the starting steps
     */

    public Set<String> findStartingSteps(
            List<List<String>> dependencies) {

        Set<String> allSteps = new HashSet<>();
        Set<String> dependentSteps = new HashSet<>();
        Set<String> startingSteps = new HashSet<>();

        for (List<String> dependency: dependencies){
            for (String dependency1: dependency){
                allSteps.add(dependency1);
                dependentSteps.add(dependency.getLast());
            }
        }

        for (String allStep: allSteps){
            if(!dependentSteps.contains(allStep)){
                startingSteps.add(allStep);
            }
        }
        return  startingSteps;
/*   Optimised solution
     for (List<String> dependency : dependencies) {
            String from = dependency.get(0);
            String to = dependency.get(1);

            allSteps.add(from);
            allSteps.add(to);

            dependentSteps.add(to);
        }

        allSteps.removeAll(dependentSteps);
        return allSteps;*/
    }




    public record Transaction(String txId, String accountId, String currency, BigDecimal amount, long timestamp, String status){}

}
