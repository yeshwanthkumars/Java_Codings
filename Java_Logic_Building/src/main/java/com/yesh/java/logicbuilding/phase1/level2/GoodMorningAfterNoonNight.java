package com.yesh.java.logicbuilding.phase1.level2;

import java.util.*;

//5. Take the hour of the day (0–23) and print “Good Morning”, “Good Afternoon”, “Good Evening”, or “Good Night”.

public class GoodMorningAfterNoonNight {

    public static void checkHour(int hour){

        if (hour < 0 || hour > 23) {
            System.out.println("Invalid time");
        } else if (hour < 12) {
            System.out.println("Good Morning");
        } else if (hour < 17) {
            System.out.println("Good Afternoon");
        } else if (hour < 21) {
            System.out.println("Good Evening");
        } else {
            System.out.println("Good Night");
        }
    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a hour: ");
        int hour = sc.nextInt();
        checkHour(hour);

    }
}
