package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GroupAnagramsTest {

    @Test
    public void testMatchingWords (){
        GroupAnagrams solution = new GroupAnagrams();

        assertEquals(
                List.of( List.of("eat","tea","ate") ),
                solution.groupAnagrams (new String[]{"eat","tea","ate"})
        );
    }

    //@Test
    public void testMatchingWords1 (){
        GroupAnagrams solution = new GroupAnagrams();

        assertEquals(
                List.of( List.of("eat", "tea", "ate") , List.of("tan", "nat") , List.of("bat")),
                solution.groupAnagrams (new String[]{"eat", "tea", "tan", "ate", "nat", "bat"})
        );
    }

    @Test
    void groupsAnagrams() {
        GroupAnagrams solver = new GroupAnagrams();

        List<List<String>> actual = solver.groupAnagrams(
                new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}
        );

        List<List<String>> expected = List.of(
                List.of("eat", "tea", "ate"),
                List.of("tan", "nat"),
                List.of("bat")
        );

        assertEquals(normalize(expected), normalize(actual));
    }

    private static List<List<String>> normalize(
            List<List<String>> groups) {

        List<List<String>> normalized = new ArrayList<>();

        for (List<String> group : groups) {
            List<String> sortedGroup = new ArrayList<>(group);
            sortedGroup.sort(Comparator.naturalOrder());
            normalized.add(sortedGroup);
        }


        normalized.sort(
                Comparator.comparing(group -> String.join(",", group))
        );

        return normalized;
    }

    private Set<List<String>> normalizeUsingStream(
            List<List<String>> groups) {

        return groups.stream()
                .map(group -> group.stream()
                        .sorted()
                        .toList())
                .collect(Collectors.toSet());
    }
}
