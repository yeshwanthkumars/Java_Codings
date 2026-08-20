package com.yesh.java.number.lcm;

import java.util.*;

public class LCM_BruteForce {

    public static int lcm(int a, int b){

        int res = Math.max(a,b);

        while(true){

            if(res%a==0 && res%b==0){
                break;
            }

            res++;
        }

        return res;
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
