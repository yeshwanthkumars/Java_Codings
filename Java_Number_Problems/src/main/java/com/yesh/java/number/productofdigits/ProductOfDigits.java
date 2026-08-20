package com.yesh.java.number.productofdigits;

import java.util.Scanner;

public class ProductOfDigits {

    public static int productOfDigits(int n) {

        int product=1;
        while(n>0){
            int rem = n%10;
            product*=rem;
            n=n/10;
        }
        return product;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find the product of digits: ");
        int number = sc.nextInt();
        System.out.println(productOfDigits(number));

    }
}
