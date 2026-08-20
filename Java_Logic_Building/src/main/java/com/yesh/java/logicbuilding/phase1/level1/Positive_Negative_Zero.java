package com.yesh.java.logicbuilding.phase1.level1;

//1. Take a number and print whether its positive, negative, zero

import java.util.Scanner;

public class Positive_Negative_Zero {

    public static String checkNumberNature(int n){
        if(n<0){
            return "Negative";
        }
        else if(n>0){
            return "Positive";
        }
        else{
            return "Zero";
        }
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check postive or negative or zero");
        int number = sc.nextInt();
        System.out.println(checkNumberNature(number));



    }
}
