package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class PartionByEvenOdd {

    public static void main(String args[]){

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        Map<Boolean,List<Integer>> evenandOdd = numbers.stream()
                .collect(Collectors.partitioningBy(
                        n -> n % 2 == 0
                ));
        System.out.println(evenandOdd);

    }
}
