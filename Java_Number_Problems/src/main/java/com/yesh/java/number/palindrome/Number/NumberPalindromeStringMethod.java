package com.yesh.java.number.palindrome.Number;

import java.util.*;

public class NumberPalindromeStringMethod {

    public static boolean isPalindrome(int number){
        if(number<0){
            return false;
        }

        String str = String.valueOf(number);

        int left =0;
        int right =str.length()-1;

        while(left<right){

            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }

            left++;
            right--;

        }

        return true;
    }


    public static void main (String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to Check Palindrome: ");
        int number = sc.nextInt();

        System.out.println(isPalindrome(number));

    }
}
