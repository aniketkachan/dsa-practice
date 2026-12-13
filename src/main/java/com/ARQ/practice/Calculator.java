package com.ARQ.practice;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

public class Calculator {

    public static final Map<String, IntBinaryOperator> operatorMap = Map.of(
            "+", Math::addExact,
            "-", Math::subtractExact,
            "*", Math::multiplyExact,
            "/", Math::divideExact
    );

    public static final Map<String, IntUnaryOperator> unaryOperatorMap = Map.of(
            "neg", Math::negateExact,
            "abs", Math::abs

    );



    public int evaluate(String[] tokens){

        Deque<Integer> operands = new ArrayDeque<>();

        if (tokens == null){
            throw new IllegalArgumentException("Invalid Input");
        }

        for (int i = 0; i < tokens.length; i++){
            String token = tokens[i];
            try{
                int operand = Integer.parseInt(token);
                operands.addLast(operand);
            }catch ( NumberFormatException nfe){

                if (token == null){
                    throw new IllegalArgumentException("Invalid Operator");
                }
                if (!operatorMap.containsKey(token)
                        && !unaryOperatorMap.containsKey(token)
                        && !( "drop".equals(token) || "dup".equals(token) || "swap".equals(token) )){
                    throw new IllegalArgumentException("Not supported token");
                }

                if (unaryOperatorMap.containsKey(token)  || ( "drop".equals(token) || "dup".equals(token) )){
                    if (operands.isEmpty()) {
                        throw new IllegalArgumentException(
                                "Not enough operands for unary operator"
                        );
                    }
                    int operand = operands.pollLast();
                    if (token.equals("dup")){
                        operands.addLast(operand);
                        operands.addLast(operand);
                    }else if ("drop".equals(token)){
                        continue;
                    }else {
                        operands.addLast(unaryOperatorMap.get(token).applyAsInt(operand));
                    }

                    continue;
                }

                if (operands.size()<2){
                    throw new IllegalArgumentException("Not enough Operand to perform the calculation");
                }

                int right = operands.pollLast();
                int left = operands.pollLast();
                if ("swap".equals(token)){
                    operands.addLast(right);
                    operands.addLast(left);
                }else{
                    operands.addLast(execute(token, left, right));
                }

            }
        }

        if (operands.size() != 1){
           throw new IllegalArgumentException("Not a complete expression");
        }

        return operands.removeLast();
    }

    private int execute (String token, int left, int right){

        return operatorMap.get(token).applyAsInt(left, right);
    }
}
