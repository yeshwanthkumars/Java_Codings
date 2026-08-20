package com.yesh.java.number.absolutenumber;

import java.util.Scanner;

public class AbsoluteNumber_BruteForce {

    public static int absolute(int a){
        if(a<0){
            return -a;
        }
        return a;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to convert absolute value: ");
        int a = sc.nextInt();

        System.out.println(absolute(a));

    }
}
