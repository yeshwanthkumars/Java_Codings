package com.yesh.java.number.lcm;

import java.util.Scanner;

public class LCM_Optimized {

    public static int gcd(int a, int b){
        a=Math.abs(a);
        b=Math.abs(b);

        while(b!=0){
            int temp =b;
            b=a%b;
            a=temp;
        }
        return a;
    }

    public static int lcm(int a,int b){
        return (a*b)/gcd(a,b);
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 1st number: ");
        int n1 = sc.nextInt();
        System.out.println("Enter a 2nd number: ");
        int n2 = sc.nextInt();
        System.out.println(lcm(n1,n2));
    }

}
