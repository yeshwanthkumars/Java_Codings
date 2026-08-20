package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;

public class HighestPaidEmpByDept {

    public static void main(String args[]){

        List<Employees> emp = Arrays.asList(
                new Employees("Yeshwanth", 20000L,25,"Developer"),
                new Employees("Vishal",40000L,26,"QA"),
                new Employees("Gokul",60000L,24,"Manager"),
                new Employees("Raj",3000L,23,"Developer"),
                new Employees("Kumar",10000L,23,"QA"),
                new Employees("Ram",5000L,21,"QA")

        );


        Map<String, Optional<Employees>> highestPaid = emp.stream()
                .collect(Collectors.groupingBy(
                        Employees::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparing(Employees::getSalary)
                        )));

        highestPaid.forEach((dept, emplyoee) ->
                System.out.println(dept + " -> " + emplyoee.orElse(null)));

    }
}
