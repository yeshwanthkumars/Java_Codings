package com.yesh.java.number.squareroot;

import java.util.Scanner;

public class SquareRoot_Binary {

    public static int squareRoot(int n){

        int left =1;
        int right =n;
        int ans=0;

        while(left<=right){

            int mid = (left+right)/2;
            int value = mid*mid;
            if(value<=n){
                ans = mid;
                left = mid+1;
            }
            else{
                right =mid-1;
            }
        }

        return ans;
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find square root: ");
        int number = sc.nextInt();
        System.out.println(squareRoot(number));

    }
}
