package com.capitalone;

import com.capitalone.easy.ContainsDuplicate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContainsDuplicateTest {

    ContainsDuplicate solution;
    @BeforeEach
    public void setup(){
        solution = new ContainsDuplicate();
    }
    @Test
    public void shouldFindDuplicate(){
        Assertions.assertTrue(
                solution.containsDuplicate(new int[]{1, 2, 3, 1})
        );
    }
    @Test
    public void shouldSkipUnique(){
        Assertions.assertFalse(
                solution.containsDuplicate(new int[]{1, 2, 3, 4})
        );
    }
}
