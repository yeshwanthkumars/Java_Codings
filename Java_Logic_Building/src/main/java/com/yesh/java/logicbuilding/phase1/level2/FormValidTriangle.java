package com.yesh.java.logicbuilding.phase1.level2;

import java.util.*;

//1. Take three sides and check if they form a valid triangle.

public class FormValidTriangle {

    public static Boolean isValidTriangle(int a,int b,int c){

        return a > 0 && b > 0 && c > 0 && a+b > c && a+c >b && b+c >a;

    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a 1st side: ");
        int a = sc.nextInt();
        System.out.println("Enter a 2nd side: ");
        int b = sc.nextInt();
        System.out.println("Enter a 3rd side: ");
        int c = sc.nextInt();
        System.out.println(isValidTriangle(a,b,c));

    }
}
