package com.yesh.java.javastreams;

import java.util.*;
import java.util.stream.*;

public class maxoccurancearraystring {

    public static void main(String args[]){

        String[] sentences = {
                "hello world",
                "java programming",
                "java Skills",
                "hello world",
                "stream api",
                "java programming",
                "hello world",
                "data structures",
                "java programming",
                "stream apii"
        };

       String occurance = Arrays.stream(sentences)
               .collect(Collectors.groupingBy(
                       word -> word,
                       Collectors.counting()
               ))
               .entrySet()
               .stream()
               .peek(word-> System.out.println("word->"+word))
               .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
               .map(Map.Entry::getKey)
               .findFirst().orElse(null);

        System.out.println(occurance);

        String wordCount = Arrays.stream(sentences)
                .flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
                .collect(Collectors.groupingBy(
                        String::toLowerCase,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .peek(word-> System.out.println("word->"+word))
                .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);

        System.out.println(wordCount);
    }
}
