package com.yesh.java.number.palindrome.String;

import java.util.Scanner;

public class StringPalindrome_StringBuilder {

    public static boolean isPalindrome(String s){

        if(s==null){
            return false;
        }

        String reversed = new StringBuilder(s).reverse().toString();

        return s.equals(reversed);

    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word to Check Palindrome: ");
        String word = sc.next();

        System.out.println(isPalindrome(word));


    }

}
