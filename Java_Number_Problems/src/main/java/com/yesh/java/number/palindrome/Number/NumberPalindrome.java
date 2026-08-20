package com.yesh.java.number.palindrome.Number;

import java.util.*;


public class NumberPalindrome {

        public static boolean isPalindrome(int x) {

            if(x<0){
                return false;
            }

            int original = x;
            int reverse =0;
            int last;

            while(x!=0){
                last = x%10;
                reverse = (reverse*10)+last;
                x=x/10;
            }
            return reverse==original;
        }




    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to Check Palindrome: ");
        int number = sc.nextInt();

        System.out.println(isPalindrome(number));


    }
}
