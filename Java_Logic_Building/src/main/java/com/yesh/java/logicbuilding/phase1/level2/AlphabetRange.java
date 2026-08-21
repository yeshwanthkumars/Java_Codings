package com.yesh.java.logicbuilding.phase1.level2;

import java.util.*;

//8. Take an alphabet character and check if it lies between ‘a’ and ‘m’ or ‘n’ and ‘z’.

public class AlphabetRange {

    public static void alphabet(char ch){
        ch = Character.toLowerCase(ch);
        if (ch >= 'a' && ch <= 'm') {
            System.out.println("Character lies between a and m");
        } else if (ch >= 'n' && ch <= 'z') {
            System.out.println("Character lies between n and z");
        } else {
            System.out.println("Invalid input or uppercase letter");
        }
    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        char ch = sc.next().charAt(0);
        alphabet(ch);

    }
}
