package com.yesh.java.codingworkbook.dates;

public class DaysBetweenDates {

    public static void main(String[] args) {

        int day1 = 10, month1 = 7, year1 = 2024;
        int day2 = 15, month2 = 7, year2 = 2024;

        int totalDays1 = totalDays(day1, month1, year1);
        int totalDays2 = totalDays(day2, month2, year2);

        System.out.println(Math.abs(totalDays2 - totalDays1));
    }

    static int totalDays(int day, int month, int year) {

        int days = day;
        System.out.println("days->"+days);

        // Add days of previous months
        for (int i = 1; i < month; i++) {
            days += daysInMonth(i, year);
            System.out.println("i-> "+i+" days-> "+days);
        }

        // Add days of previous years
        for (int i = 1; i < year; i++) {
            days += isLeapYear(i) ? 366 : 365;
        }

        return days;
    }

    static int daysInMonth(int month, int year) {

        switch (month) {
            case 1: return 31;
            case 2: return isLeapYear(year) ? 29 : 28;
            case 3: return 31;
            case 4: return 30;
            case 5: return 31;
            case 6: return 30;
            case 7: return 31;
            case 8: return 31;
            case 9: return 30;
            case 10:return 31;
            case 11:return 30;
            case 12:return 31;
        }

        return 0;
    }

    static boolean isLeapYear(int year) {

        return (year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0);
    }
}
