package com.yesh.java.logicbuilding.phase1.level2;

//9. Take a day number (1–7) and print the corresponding day name.

import java.util.*;

public class Days {

    public static void showDays(int day){

        switch (day){

            case 1 :
                System.out.println("Sunday");
                break;
            case 2 :
                System.out.println("Monday");
                break;
            case 3 :
                System.out.println("Tuesday");
                break;
            case 4 :
                System.out.println("Wednesday");
                break;
            case 5 :
                System.out.println("Thursday");
                break;
            case 6 :
                System.out.println("Friday");
                break;
            case 7 :
                System.out.println("Saturday");
                break;
            default :
                System.out.println("Invalid day");
        }

    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a day in number: ");
        int day = sc.nextInt();
        showDays(day);
    }
}
