package com.capco;

public class NonRepeatingCharacter {

    /*
    e.g
    Input	Output
"leetcode"	0
"loveleetcode"	2
"aabb"	-1
"a"	0
"aabbc"	4
"aabccd"	2
        Time complexity	O(n)
        Auxiliary space	O(1)
     */
    public int firstUniqChar(String s) {

        int[] frequence = new int[26];

        for (int i=0; i< s.length(); i++){
            char currentChar = s.charAt(i);
            frequence[currentChar-'a']++;
        }

        for (int i=0; i< s.length(); i++){
            char currentChar = s.charAt(i);
            if ( frequence[currentChar-'a'] == 1 ){
                return i;
            }
        }
        return -1;
    }
}
