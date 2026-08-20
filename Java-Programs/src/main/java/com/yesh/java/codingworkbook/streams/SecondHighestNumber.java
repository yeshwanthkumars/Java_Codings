package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class SecondHighestNumber {

    public static void main(String args[]){

         List<Integer> numbers = Arrays.asList(2,20,12,25,1,5,8,10);

         Optional<Integer> highest = numbers.stream()
                 .sorted(Comparator.reverseOrder())
                 .skip(1)
                 .findFirst();

         highest.ifPresent(n-> System.out.println(n));




    }
}
