package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class SumOfEvenNumbers {

    public static void main (String args[]){

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);


        long sum = numbers.stream()
                .filter(n->n%2==0)
                .reduce(0,Integer::sum);

        System.out.println(sum);


        int sum1 = numbers.stream()
                .filter(n->n%2==0)
                .mapToInt(n->n)
                .sum();
        System.out.println(sum1);

        int sum2 = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.summingInt(n->n));

        System.out.println(sum2);

    }
}
