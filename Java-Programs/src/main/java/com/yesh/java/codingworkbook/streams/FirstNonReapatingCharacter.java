package com.yesh.java.codingworkbook.streams;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.*;

public class FirstNonReapatingCharacter {

    public static void main(String args[]){

        String name = "programming";


        Optional<Character> word = name.chars()
                .mapToObj(c-> (char)c)
                .collect(Collectors.groupingBy(
                        n->n,
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .peek(n-> System.out.println(n))
                .filter(e->e.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst();

        word.ifPresent(n-> System.out.println(n));

    }
}
