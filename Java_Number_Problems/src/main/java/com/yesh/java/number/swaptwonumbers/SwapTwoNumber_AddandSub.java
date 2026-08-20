package com.yesh.java.number.swaptwonumbers;

import java.util.Scanner;

public class SwapTwoNumber_AddandSub {

    public static void swap(int a, int b){

        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("After Swap 1st value: "+a);
        System.out.println("After Swap 2nd value: "+b);
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st value: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd value: ");
        int b=sc.nextInt();

        swap(a,b);
    }
}
