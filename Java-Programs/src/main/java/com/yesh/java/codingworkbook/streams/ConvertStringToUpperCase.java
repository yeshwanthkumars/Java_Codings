package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class ConvertStringToUpperCase {

    public static void main(String args[]){

        List<String> names = Arrays.asList("java","springboot","python");

        names.stream().map(n->n.toUpperCase())
                .forEach(System.out::println);

    }
}
