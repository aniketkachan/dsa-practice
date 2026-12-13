package com.capitalone;

import com.capitalone.easy.ValidAnagram;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ValidAnagramTest {

    @Test
    public void shouldCheckValidAnagram(){
        ValidAnagram solution = new ValidAnagram();
        Assertions.assertTrue(solution.isAnagram("anagram", "nagaram"));
    }

    @Test
    public void shouldCheckInValidAnagram(){
        ValidAnagram solution = new ValidAnagram();
        Assertions.assertFalse(solution.isAnagram("rat", "car"));
    }
}
