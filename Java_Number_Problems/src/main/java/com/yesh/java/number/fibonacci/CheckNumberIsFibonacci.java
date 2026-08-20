package com.yesh.java.number.fibonacci;

import java.util.Scanner;

public class CheckNumberIsFibonacci {

    public static boolean isFibonacci(int n) {

        if (n < 0) {
            return false;
        }

        int n1 = 0;
        int n2 = 1;

        while (n1 <= n) {

            if (n1 == n) {
                return true;
            }

            int n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
        }

        return false;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check is fibonacci number: ");
        int n = sc.nextInt();

        isFibonacci(n);

    }
}
