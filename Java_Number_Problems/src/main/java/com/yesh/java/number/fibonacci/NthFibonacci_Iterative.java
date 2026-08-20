package com.yesh.java.number.fibonacci;

import java.util.Scanner;

public class NthFibonacci_Iterative {

    public static int fibonacci(int n) {

        if (n < 0) {
            return -1;
        }

        if (n == 0 || n == 1) {
            return n;
        }

        int n1 = 0;
        int n2 = 1;

        for (int i = 2; i <= n; i++) {

            int n3 = n1 + n2;

            n1 = n2;
            n2 = n3;
        }

        return n2;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print fibonacci series: ");
        int n = sc.nextInt();
        System.out.print(fibonacci(n));
    }
}
