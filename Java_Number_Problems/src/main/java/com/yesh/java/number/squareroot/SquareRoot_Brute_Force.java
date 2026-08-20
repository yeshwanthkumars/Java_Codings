package com.yesh.java.number.squareroot;

import java.util.Scanner;

public class SquareRoot_Brute_Force {

    public static int squareRoot(int n){

        int ans=0;

        if(n<0){
            return -1;
        }

        for(int i=1; i<=n;i++){
            if(i*i<=n){
                ans=i;
            }
            else{
                break;
            }
        }

        return ans;
    }

    public static int squareRoot1(int n) {

        if (n < 0) {
            return -1;
        }

        for (int i = 1; i * i <= n; i++) {

            if (i * i == n) {
                return i;
            }
        }

        return -1;
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find square root: ");
        int number = sc.nextInt();
        System.out.println(squareRoot1(number));

    }
}
