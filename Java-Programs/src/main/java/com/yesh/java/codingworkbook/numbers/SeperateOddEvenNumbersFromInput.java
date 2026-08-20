package com.yesh.java.codingworkbook.numbers;

public class SeperateOddEvenNumbersFromInput {

    public static void main(String[] args) {


        int num = 13245789;

        /*
        Output: Even Numbers: 2 4 8
                Odd Numbers: 1 3 5 7 9
        */

        // String
        String strinput = String.valueOf(num);
        String[] array = strinput.split("");
        String odd = "";
        String even = "";
        for(String val : array){
            int covertInt = Integer.valueOf(val);
            if(covertInt % 2 == 0){
                even += covertInt;
            }
            else{
                odd += covertInt;
            }
        }
        System.out.println(odd);
        System.out.println(even);
    }
}
