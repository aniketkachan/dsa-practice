package com.ARQ.practice;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

//After each token, the stack contains the values of completed subexpressions that are still waiting to be combined.
//Each token is processed once, with constant-time stack operations, so time is O(n). The stack can hold O(n) operands in the worst case, so auxiliary space is O(n)
public class RpnCalculator {
    public int evaluate(String[] tokens) {
        Deque<Integer> operands = new ArrayDeque<>();
        List<String> operators = List.of("+", "-", "/", "*");

        if (tokens == null || tokens.length==0){
            throw new IllegalArgumentException("Invalid Input");
        }

        for (String token : tokens){
             try{
                 operands.offerLast(Integer.parseInt(token));
             }catch (NumberFormatException nfe){

                 if (!operators.contains(token)) {
                     throw new IllegalArgumentException("Unknown token "+token);
                 }
                 if (operands.size()<2){
                     throw new IllegalArgumentException("Too few operands.");
                 }
                 int right = operands.removeLast();
                 int left = operands.removeLast();
                 operands.addLast(execute (token, left, right));
             }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException(
                    "Expression must produce exactly one result."
            );
        }
        return operands.removeLast();
    }

    private static int execute(String operator, int left, int right) {
        int result=0;
        switch (operator){
            case "+":
                result = Math.addExact(left, right);
                break;
            case "-":
                result = Math.subtractExact(left, right);
                break;
            case "*":
                result = Math.multiplyExact(left, right);
                break;
            case "/":
                result = Math.divideExact(left, right);
                break;
            default:
                throw new IllegalArgumentException(
                        "Unsupported operator: " + operator
                );
        }
        return result;
    }
}

//["5", "2", "-", "3", "*"] -> ((5-2) * 3) = 9
