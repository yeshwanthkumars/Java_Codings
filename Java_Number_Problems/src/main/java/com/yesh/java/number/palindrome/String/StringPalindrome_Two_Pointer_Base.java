package com.yesh.java.number.palindrome.String;

import java.util.Scanner;

public class StringPalindrome_Two_Pointer_Base {

    public static boolean isPalindrome(String s){

        if(s==null){
            return false;
        }

        int left = 0;
        int right = s.length()-1;

        while(left<right){

            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;

        }
        return true;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word to Check Palindrome: ");
        String word = sc.next();

        System.out.println(isPalindrome(word));


    }
}
