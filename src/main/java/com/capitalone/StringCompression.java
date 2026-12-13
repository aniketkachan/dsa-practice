package com.capitalone;

/*
    Read and Write Two Pointers pattern

    Given an array of characters chars, compress it using the following algorithm:
For each group of consecutive repeating characters:
- If the group's length is 1, write only the character.
- Otherwise, write the character followed by the group's length.
The compressed characters must be stored in the original input array.

Return the new length of the compressed array.
You must implement the solution using constant auxiliary space.
e.g Input: chars = ['a','a','b','b','c','c','c']
Output: 6 Modified array: ['a','2','b','2','c','3']

Input: chars = ['a','b','b','b','b','b','b', 'b','b','b','b','b','b']
Output: 4
Modified array: ['a','b','1','2']

    This problem uses the Read and Write Two Pointers pattern, similar to Move Zeroes, which we completed earlier.
    Maintain two pointers:
    - read — to traverse the original array and count consecutive repeating characters.
    - write — to track where to place the next compressed character.

Notice that read is never reset to zero inside the outer loop.
The inner loop consumes characters, and the next iteration of the outer loop continues from where the previous iteration stopped.
Time complexity O(n)

Auxiliary space under stated constraints O(1)

 */
public class StringCompression {

    public int compress(char[] chars) {

        int read=0;
        int write=0;

        while ( read < chars.length){

            char currentChar = chars[read];
            int count =0;
            // 1. Count consecutive occurrences using an inner while loop
            while (read < chars.length
                    && currentChar == chars[read]){
                count++;
                read++;
            }
            // 2. Write the current character
            chars[write] = currentChar;
            write++;
            // 3. If count > 1, write each digit of count
            if (count > 1){
                String countStr = String.valueOf(count);

                for (int i = 0; i < countStr.length(); i++){
                    chars[write] = countStr.charAt(i);
                    write++;
                }
            }
        }

        return write;
    }
}
