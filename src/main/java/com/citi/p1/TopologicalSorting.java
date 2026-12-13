package com.citi.p1;

import java.math.BigDecimal;
import java.util.*;

public class TopologicalSorting {


    /*
    Problem 5 — Part 2: Topological Sorting
    Given the dependencies, return a valid execution order for all payment processing steps.

    List<List<String>> dependencies = List.of(
    List.of("VALIDATE", "FX_RATE"),
    List.of("FX_RATE", "EXECUTE"),
    List.of("EXECUTE", "SETTLE"),
    List.of("FX_RATE", "AUDIT")
);
Output - [VALIDATE, FX_RATE, EXECUTE, AUDIT, SETTLE]
Another valid output is: [VALIDATE, FX_RATE, AUDIT, EXECUTE, SETTLE]
BFS - Breadth First Search   {Kahn's algorithm}
     */
    public List<String> getExecutionOrder(
            List<List<String>> dependencies) {

        Map<String, List<String>> graph = new HashMap<>();
        Map<String, Integer> inDegree = new HashMap<>();

        for (List<String> dependency : dependencies) {
            String from = dependency.get(0);
            String to = dependency.get(1);

            // TODO 1: Add edge from -> to in graph
            graph.computeIfAbsent(from, k -> new ArrayList<>()).add(to);

            // TODO 2: Initialise in-degree for from
            inDegree.putIfAbsent(from, 0);

            // TODO 3: Increment in-degree for to
            inDegree.merge(to, 1, Integer::sum);
        }
        Queue<String> queue = new ArrayDeque<>();
        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {

            // TODO: If in-degree is 0,
            // add the step to the queue.
            if (entry.getValue().compareTo(0) == 0){
                queue.add(entry.getKey());
            }
        }
        List<String> result = new ArrayList<>();
        while (!queue.isEmpty()) {

            String current = queue.poll();
            result.add(current);

            for (String next : graph.getOrDefault(
                    current, Collections.emptyList())) {

                // TODO 1:
                // Decrease in-degree of next by 1
                inDegree.merge(next, -1, Integer::sum);

                // TODO 2:
                // Check if in-degree of next becomes 0
                if (inDegree.get(next) == 0){
                    queue.add(next);
                }

                // TODO 3:
                // If it becomes 0, add next to queue
            }
        }

        if (result.size() != inDegree.size()) {
            throw new IllegalStateException(
                    "Circular dependency detected"
            );
        }
        return result;
    }

    /*
    Problem 6 — Organisational Hierarchy [Depth-first-search]
    *  A company maintains employee-manager relationships.
Each employee has one direct manager, except the CEO.

Map<String, String> employeeManager = Map.of(
    "Alice", "CEO",
    "Bob", "Alice",
    "Charlie", "Alice",
    "David", "Bob",
    "Eve", "Bob",
    "Frank", "Charlie"
);

Task 1 — Find all direct and indirect reports

    *
    * */
    public Set<String> getAllReports(
            Map<String, String> employeeManager,
            String manager) {

        Map<String, List<String>> managerReports = new HashMap();
        for (Map.Entry<String, String> stringStringEntry : employeeManager.entrySet()) {
            managerReports.computeIfAbsent(stringStringEntry.getValue(), k -> new ArrayList<>()).add(stringStringEntry.getKey());
        }

        // Your implementation
        Set<String> result = new HashSet<>();
        dfs(manager, managerReports, result);

        return result;
    }

    public void dfs(
            String manager,
            Map<String, List<String>> managerReports,
            Set<String> result) {

        for (String employee : managerReports.getOrDefault(
                manager, Collections.emptyList())) {

            // TODO 1: Add employee to result
            if ( result.add(employee) ){
                // TODO 2: Recursively find this employee's reports
                dfs(employee, managerReports, result);
            }
        }
    }

    public static void main (String[] args){
        TopologicalSorting sorting = new TopologicalSorting();

        List<List<String>> dependencies = List.of(
                List.of("VALIDATE", "FX_RATE"),
                List.of("FX_RATE", "EXECUTE"),
                List.of("EXECUTE", "SETTLE"),
                List.of("FX_RATE", "AUDIT")
        );
        System.out.println("Breadth first search: "+sorting.getExecutionOrder(dependencies) );;

        Map<String, String> employeeManager = Map.of(
                "Alice", "CEO",
                "Bob", "Alice",
                "Charlie", "Alice",
                "David", "Bob",
                "Eve", "Bob",
                "Frank", "Charlie"
        );
        System.out.println(STR."DFS result \{sorting.getAllReports(employeeManager, "Alice")}");
    }

}
