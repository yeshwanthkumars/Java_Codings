package com.yesh.java.codingworkbook.streams;

import java.util.stream.*;
import java.util.*;

public class JoinListofString {

    public static void main(String args[]){


        List<String> name = Arrays.asList("I", "am", "Yeshwanth");

        String list = name.stream().collect(Collectors.joining(" "));

        System.out.println(list);


    }
}
