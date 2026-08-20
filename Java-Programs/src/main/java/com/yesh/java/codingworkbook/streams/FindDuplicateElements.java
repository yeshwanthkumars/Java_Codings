package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class FindDuplicateElements {

    public static void main(String args[]){

        List<Integer> numberswithduplicate = Arrays.asList(5,3,1,2,9,1,2,5,3,11);

        Set<Integer> withoutduplicates = new HashSet<>();

        List<Integer> dup = numberswithduplicate.stream()
                .filter(n->!withoutduplicates.add(n))
                .toList();

        System.out.println(dup);
    }
}
