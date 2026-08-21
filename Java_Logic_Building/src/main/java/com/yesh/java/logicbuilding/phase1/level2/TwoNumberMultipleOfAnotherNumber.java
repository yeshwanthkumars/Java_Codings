package com.yesh.java.logicbuilding.phase1.level2;

import java.util.*;

//4. Check if one of two given numbers is a multiple of the other.

public class TwoNumberMultipleOfAnotherNumber {

    public static void givenNumberisMultiple(int a, int b){
        if(a%b==0 || b%a==0){
            System.out.println("One multiple of another");
        }
        else{
            System.out.println("Niether number is a multiple");
        }
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 1st number: ");
        int a = sc.nextInt();
        System.out.println("Enter a 2nd number: ");
        int b = sc.nextInt();
        givenNumberisMultiple(a,b);
    }
}
