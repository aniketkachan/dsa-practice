package com.ARQ.practice;

import java.util.*;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

//After each token, the stack contains the values of completed subexpressions that are still waiting to be combined.
//Each token is processed once, with constant-time stack operations, so time is O(n). The stack can hold O(n) operands in the worst case, so auxiliary space is O(n)


/*

    Max is another binary operator, so it uses the existing operand validation and stack handling. I only needed to register the token and implement its calculation.

    I replaced the binary-operator switch with a map from tokens to functions.
    The evaluator handles operand validation and stack operations, while the registry defines each calculation.
    Adding another binary operator now requires one registry entry.
 */
public class RpnCalculatorV1 {

    private static final Map<String, IntBinaryOperator> binaryOperatorMap = Map.of(
            "+", Math::addExact,
            "-", Math::subtractExact,
            "/", Math::divideExact,
            "*", Math::multiplyExact,
            "max", Math::max
            );

    private static final Map<String, IntUnaryOperator> unaryOperatorMap = Map.of(
            "neg", Math::negateExact
    );

    public int evaluate(String[] tokens) {
        Deque<Integer> operands = new ArrayDeque<>();

        if (tokens == null || tokens.length==0){
            throw new IllegalArgumentException("Invalid Input");
        }

        for (String token : tokens){
             try{
                 operands.offerLast(Integer.parseInt(token));
             }catch (NumberFormatException nfe){

                 if (!unaryOperatorMap.containsKey(token) && !binaryOperatorMap.containsKey(token) ) {
                     throw new IllegalArgumentException("Unknown token "+token);
                 }
                 if (Objects.equals("neg", token)){
                     if (operands.isEmpty()){       //The number of operands required depends on the operator.
                                                    // I validate the stack before removing values: one for negation, two for arithmetic
                         throw new IllegalArgumentException("Too few operands for neg");
                     }
                     Integer last = operands.pollLast();
                     operands.offerLast(-last);
                     continue;
                 }
                 if (operands.size()<2){
                     throw new IllegalArgumentException("Too few operands.");
                 }


                 int right = operands.removeLast();
                 int left = operands.removeLast();
                 operands.addLast (binaryOperatorMap.get(token).applyAsInt(left, right));
             }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException(
                    "Expression must produce exactly one result."
            );
        }
        return operands.removeLast();
    }

}

//["5", "2", "-", "3", "*"] -> ((5-2) * 3) = 9
