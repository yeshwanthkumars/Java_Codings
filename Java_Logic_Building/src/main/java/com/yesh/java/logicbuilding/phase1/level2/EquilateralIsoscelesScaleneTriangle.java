package com.yesh.java.logicbuilding.phase1.level2;

import java.util.Scanner;

//2. If the sides form a valid triangle, determine whether it is equilateral, isosceles, or scalene.

public class EquilateralIsoscelesScaleneTriangle {

    public static void isWhatKindOfTriangle(int a, int b, int c){

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Equilateral Triangle");
            } else if (a == b || b == c || a == c) {
                System.out.println("Isosceles Triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        } else {
            System.out.println("Not a valid triangle");
        }

    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a 1st side: ");
        int a = sc.nextInt();
        System.out.println("Enter a 2nd side: ");
        int b = sc.nextInt();
        System.out.println("Enter a 3rd side: ");
        int c = sc.nextInt();
       isWhatKindOfTriangle(a,b,c);

    }
}
