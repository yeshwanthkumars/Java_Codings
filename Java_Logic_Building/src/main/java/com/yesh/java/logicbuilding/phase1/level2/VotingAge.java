package com.yesh.java.logicbuilding.phase1.level2;

import java.util.*;

//6. Check voting eligibility for a given age (18+).

public class VotingAge {

    public static String eligibility(int age){

        return age >=18 ?
                "You are eligible to Vote.."
                : "You are not eligible to Vote..";
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        System.out.println(eligibility(age));
    }
}
