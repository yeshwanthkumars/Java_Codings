package com.yesh.java.number.largetthreeortwonumbers;

import java.util.Scanner;

public class LargestThree {

    public static int largest(int a, int b, int c){

        if(a>=b && a>=c){
            return a;
        }
        else if(b>=c && b>=a){
            return b;
        }
        else{
            return c;
        }
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st value: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd value: ");
        int b=sc.nextInt();
        System.out.println("Enter 3rd value: ");
        int c=sc.nextInt();
        System.out.println("Largest Number: "+largest(a,b,c));
    }
}
