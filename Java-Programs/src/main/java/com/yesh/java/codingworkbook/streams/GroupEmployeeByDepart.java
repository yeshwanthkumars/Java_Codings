package com.yesh.java.codingworkbook.streams;

import java.util.*;
import java.util.stream.*;


public class GroupEmployeeByDepart {

    public static void main(String args[]){

        List<Employees> emp = Arrays.asList(
                new Employees("Yeshwanth", 20000L,25,"Developer"),
                new Employees("Vishal",40000L,26,"QA"),
                new Employees("Gokul",60000L,24,"Manager"),
                new Employees("Raj",3000L,23,"Developer"),
                new Employees("Kumar",10000L,23,"QA"),
                new Employees("Ram",5000L,21,"QA")

        );

        Map<String, List<Employees>> employee = emp.stream()
                .collect(Collectors.groupingBy(
                        Employees::getDepartment
                ));

        employee.forEach((k,v)-> System.out.println(
                k +" : "+v
        ));

        Map<String, List<String>> names = emp.stream()
                .collect(Collectors.groupingBy(
                        Employees::getDepartment,
                        Collectors.mapping(
                                Employees::getEmpName,
                                Collectors.toList())));

        System.out.println(names);
    }
}
