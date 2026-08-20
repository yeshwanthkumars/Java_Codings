package com.yesh.java.number.fibonacci;

import java.util.Scanner;

public class Fibonacci_Recursive {


    public static int fibonacci(int n){

        if(n==1 || n==2){
            return 1;
        }

        return fibonacci(n-1)+fibonacci(n-2);

    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print fibonacci series: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

    }
}
