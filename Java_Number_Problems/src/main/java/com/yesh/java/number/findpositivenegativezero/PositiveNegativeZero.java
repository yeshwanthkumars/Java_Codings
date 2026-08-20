package com.yesh.java.number.findpositivenegativezero;

import java.util.*;

public class PositiveNegativeZero {

    public static String checkNumberNature(int n){
        if(n>0){
            return "Positive";
        }

        else if(n<0){
            return "Negative";
        }

        else{
            return "Zero";
        }
    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find positive, negative, zero: ");
        int num = sc.nextInt();
        System.out.println(checkNumberNature(num));


    }
}
