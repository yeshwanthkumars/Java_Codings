package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class FIndTheFrequency {

    public static void main(String args[]) {

        List<String> names = Arrays.asList("Java","C","Go","Python");

        Map<String, Long> frequency = names.stream()
                .collect(Collectors.groupingBy(
                        n->n,
                        Collectors.counting()
                ));

        System.out.println(frequency);



    }
}
