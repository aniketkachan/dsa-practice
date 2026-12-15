package com.ARQ.practice;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/*
I use a stack to track unmatched opening brackets, because the most recently opened bracket must be closed first.
I also use a map that associates each opening bracket with its matching closing bracket.
As I scan the string, I push opening brackets onto the stack. For a closing bracket, I first check whether the stack is empty. If it is, there’s no opening bracket to match, so I return false.
Otherwise, I pop the latest opening bracket and check whether its expected closing bracket matches the current character. If they differ, I return false.
After processing the string, I return true only if the stack is empty, meaning all opening brackets were matched.
Time complexity is O(n), because each character is processed once. Worst-case auxiliary space is O(n), when all characters are opening brackets.

Key invariant: the stack contains exactly the opening brackets that have not yet been matched.
“Invariant” simply means a rule that stays true throughout the algorithm.

Complexity: O(n) time and O(n) worst-case auxiliary space.

Stack pattern — Remember for future interviews
Whenever a problem involves matching, nesting, reversing, undo operations
or processing the most recently encountered element first, consider using a Stack.
 */
public class ValidParentheses {

    Map<Character, Character> matchingPairs = Map.of(
            '(', ')',
            '[', ']',
            '{', '}'
    );
    public boolean isValid(String input){

        Deque<Character> stack = new ArrayDeque<>();
        for  (int i = 0; i < input.length(); i++){
            char parentheses = input.charAt(i);

            if (matchingPairs.containsKey(parentheses)){    // is opening parentheses
                stack.push(parentheses);
            }else {
                if (stack.isEmpty()) {
                    return false;
                }
                char latestOpeningParenthesis = stack.pop();
                if (matchingPairs.get (latestOpeningParenthesis) != parentheses){
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
