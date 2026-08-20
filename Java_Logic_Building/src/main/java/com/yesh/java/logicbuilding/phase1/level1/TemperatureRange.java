package com.yesh.java.logicbuilding.phase1.level1;

//8. Take a temperature value and print "Cold", "Warm" or "Hot" using range conditions

import java.util.Scanner;

public class TemperatureRange {

    public static String checkTemperature(int temp){

        if(temp<15)
            return "Cold";
        else if(temp<=30)
            return "Warm";
        else
            return "Hot";
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a temperature: ");
        int a = sc.nextInt();
        System.out.println(checkTemperature(a));

    }

}
