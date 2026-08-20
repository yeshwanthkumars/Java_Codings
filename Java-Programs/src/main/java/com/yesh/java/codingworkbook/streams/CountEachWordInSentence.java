package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class CountEachWordInSentence {

    public static void main(String args[]){


        String sentence = "I am Yeshwanth Java developer and spring boot developer";

        Map<String, Long> frequency = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(frequency);

    }
}
