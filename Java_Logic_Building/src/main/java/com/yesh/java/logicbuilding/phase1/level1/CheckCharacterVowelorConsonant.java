package com.yesh.java.logicbuilding.phase1.level1;

import java.util.Scanner;

//9. Take a character and check if it is Vowel or Consonant
public class CheckCharacterVowelorConsonant {

    public static String isVowelOrConsonant(char ch){

        ch = Character.toLowerCase(ch);

        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
            return "Vowel";
        }
        else{
            return "Consonent";
        }

    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character to check Vowel or Consonent: ");
        char ch = sc.next().charAt(0);
        System.out.println(isVowelOrConsonant(ch));

    }
}
