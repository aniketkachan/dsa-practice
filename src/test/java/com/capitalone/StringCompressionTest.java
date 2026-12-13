package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StringCompressionTest {

    @Test
    public void shouldCompressTheString(){
       StringCompression solution = new StringCompression();
        Assertions.assertEquals(
                6,
                solution.compress(new char[]{'a','a','b','b','c','c','c'})
        );
    }

    @Test
    public void shouldWorkWithSingleCharacter(){
        StringCompression solution = new StringCompression();
        Assertions.assertEquals(
                1,
                solution.compress(new char[]{'a'})
        );
    }

    @Test
    public void shouldWorkWithNonRepeatingCharacter(){
        StringCompression solution = new StringCompression();
        Assertions.assertEquals(
                3,
                solution.compress(new char[]{'a','b','c'})
        );
    }

    @Test
    public void shouldWorkWithTwoDigitRepeatingCharacter(){
        StringCompression solution = new StringCompression();
        Assertions.assertEquals(
                4,
                solution.compress(new char[]{'a','b','b','b','b','b','b', 'b','b','b','b','b','b'})
        );
    }

    @Test
    public void shouldWorkWithSingleMiddleCharacter(){
        StringCompression solution = new StringCompression();
        Assertions.assertEquals(
                5,
                solution.compress(new char[]{'a','a','b','c','c'})
        );
    }

    @Test
    public void shouldWorkWithDigits(){
        StringCompression solution = new StringCompression();
        Assertions.assertEquals(
                2,
                solution.compress(new char[]{'1','1','1'})
        );
    }
}
