package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class SortListOfEmpBySalary {

    public static void main(String args[]){


        List<Employees> emp = Arrays.asList(
                new Employees("Yeshwanth", 20000L,25,"Developer"),
                new Employees("Vishal",40000L,26,"QA"),
                new Employees("Gokul",60000L,24,"Manager")
        );

        emp.stream()
                .sorted(Comparator.comparing(e->e.getSalary()))
                .forEach(System.out::println);

    }
}
