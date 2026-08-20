package com.yesh.java.logicbuilding.phase1.level1;

import java.util.*;

//10. Take a character and check whether its uppercase, lowercase, a digit, or special character.

public class CheckCharacterisUpperLowerDigitSpecial {

    public static String checkCharacter(char ch){

        if(ch>='a' && ch<='z'){
            return "Lowercase";
        }
        else if(ch>='A' && ch<='Z'){
            return "Uppercase";
        }
        else if(ch>='0' && ch<='9'){
            return "Digit";
        }
        else{
            return "Special Character";
        }
    }




    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character to check is Uppercase, Lowercase, Digit or Special Character: ");
        char ch = sc.next().charAt(0);
        System.out.println(checkCharacter(ch));

    }
}
