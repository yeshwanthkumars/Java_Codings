package com.yesh.java.logicbuilding.phase1.level1;

import java.util.Scanner;

//5. Check if a given year is a leap year
public class LeapYear {

    public static String isLeapYear(int year){

        if(year%400==0){
            return "It is Leap Year";
        }

        else if(year%4==0 && year%100!=0){
            return  "It is Leap Year";
        }

        return "It is not Leap Year";

    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a year to check is leap year or not: ");
        int year = sc.nextInt();
        System.out.println(isLeapYear(year));

    }


}
