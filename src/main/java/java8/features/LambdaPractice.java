package java8.features;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class LambdaPractice {

    public static void main(String[] args) {

        record Transaction(
                String id,
                String currency,
                double amount,
                String status) {}

        List<Transaction> transactions = List.of(
                new Transaction("TXN001", "GBP", 500, "COMPLETED"),
                new Transaction("TXN002", "USD", 1500, "COMPLETED"),
                new Transaction("TXN003", "GBP", 800, "FAILED"),
                new Transaction("TXN004", "USD", 2500, "COMPLETED"),
                new Transaction("TXN005", "GBP", 1200, "COMPLETED"),
                new Transaction("TXN006", "EUR", 700, "FAILED")
        );

        Map<String, Long> completed = transactions.stream()
                .filter(n -> Objects.equals(n.status(), "COMPLETED"))
                .collect(Collectors.groupingBy(Transaction::currency,
                                                Collectors.counting()));

        List<String> list = transactions.stream().filter(n -> Objects.equals(n.status(), "COMPLETED"))
                .filter(n -> n.amount() > 1000)
                .map(Transaction::id).toList();
        System.out.println(list);

        String json = """
        {
          "id": "TXN001",
          "status": "COMPLETED"
        }
        """;

        System.out.println(json
        );

        HashMap<Integer, String> result = new HashMap<>();
        HashSet<String> seen = new HashSet<>();

        //seen.add();
        new LambdaPractice().practiceReduce();


    }


    void practiceReduce(){
        List<Integer> numbers = List.of(2, 3, 4, 5);
        //cal product of all numbers.
        Integer product = numbers.stream().reduce(1, (a, b) -> a *b );
        System.out.println(product);

        numbers = List.of(10, 15, 20, 25, 30, 35);
        //Calc sum of only even numbers.
        Integer sum = numbers.stream().filter( a -> a%2 == 0).reduce(0, Integer::sum);
        System.out.println(sum);

        record Transaction(String id, double amount, String status) {}

        List<Transaction> transactions = List.of(
                new Transaction("TXN001", 500, "COMPLETED"),
                new Transaction("TXN002", 1500, "COMPLETED"),
                new Transaction("TXN003", 800, "FAILED"),
                new Transaction("TXN004", 2500, "COMPLETED"),
                new Transaction("TXN005", 1200, "FAILED")
        );

        //Call total amt , completed transaction
        Double total = transactions.stream().filter(t -> t.status().equals("COMPLETED") )
                .map (T -> T.amount())
                .reduce(0d, (a,b) -> a + b);

        System.out.println(total);

        numbers = List.of(15, 42, 8, 67, 23, 91, 34);
        // find largest number
        Optional<Integer> largestNumber = numbers.stream().reduce((a, b) -> a > b? a : b);
        if (!largestNumber.isEmpty()) {
            System.out.println("Largest Number "+largestNumber.get());
        }

        List<String> names = List.of(
                "John",
                "Alexander",
                "Sam",
                "Christopher",
                "David"
        );
        //find longest string
        Optional<String> logestStr = names.stream().reduce((a, b) -> a.length() > b.length() ? a : b);
        if(logestStr.isPresent())
            System.out.println("Longest String "+ logestStr.get());

        record Payment(String id, BigDecimal amount, String status) {}

        List<Payment> payments = List.of(
                new Payment("P001", new BigDecimal("120.50"), "COMPLETED"),
                new Payment("P002", new BigDecimal("250.75"), "FAILED"),
                new Payment("P003", new BigDecimal("300.25"), "COMPLETED"),
                new Payment("P004", new BigDecimal("150.00"), "COMPLETED")
        );
        //total amt of completed
        Optional<BigDecimal> totalAmt = payments.stream().filter(t -> t.status.equals("COMPLETED")).map(t -> t.amount())
                .reduce( (a, b) -> a.add(b));
        totalAmt.ifPresent( a -> System.out.println(a));

        //total amount of completed payments greater than £150.
        BigDecimal totalAmtGreaterThan150 = payments.stream().filter( t -> t.status().equals("COMPLETED"))
                .filter( t -> t.amount().compareTo(new BigDecimal(150)) > 0)
                .map(Payment::amount)
                .reduce( BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Expected result: "+totalAmtGreaterThan150);

        record Payment1(
                String id,
                String currency,
                BigDecimal amount,
                String status
        ) {}

        List<Payment1> payment1s = List.of(
                new Payment1("P001", "GBP", new BigDecimal("120.50"), "COMPLETED"),
                new Payment1("P002", "USD", new BigDecimal("250.75"), "COMPLETED"),
                new Payment1("P003", "GBP", new BigDecimal("300.25"), "COMPLETED"),
                new Payment1("P004", "EUR", new BigDecimal("150.00"), "FAILED"),
                new Payment1("P005", "USD", new BigDecimal("400.00"), "COMPLETED")
        );

        //Calculate the total amount of COMPLETED payments per currency.
        Map<String, BigDecimal> totals = payment1s.stream().filter( t -> t.status().equals("COMPLETED"))
                .collect(Collectors.groupingBy( t -> t.currency(),
                        Collectors.reducing( BigDecimal.ZERO, t -> t.amount(), (a, b)-> a.add(b)  ) ) );

        System.out.println("Map : "+totals);
    }




}