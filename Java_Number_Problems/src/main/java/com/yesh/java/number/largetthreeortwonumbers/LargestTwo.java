package com.yesh.java.number.largetthreeortwonumbers;

import java.util.Scanner;

public class LargestTwo {

    public static int largest(int a, int b){

        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st value: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd value: ");
        int b=sc.nextInt();
        System.out.println("Largest Number: "+largest(a,b));
    }

}
