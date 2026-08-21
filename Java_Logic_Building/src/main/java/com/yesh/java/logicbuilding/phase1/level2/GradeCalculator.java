package com.yesh.java.logicbuilding.phase1.level2;

import java.sql.SQLOutput;
import java.util.*;

// 3. Take marks (0–100) and print the corresponding grade (A/B/C/D/F).

public class GradeCalculator {

    public static void gradeCalculator(int mark){

        if(mark>=90){
            System.out.println("Grade A");
        }
        else if(mark>=70 && mark<=90){
            System.out.println("Grade B");
        }
        else if(mark>=50 && mark<=70){
            System.out.println("Grade C");
        }
        else if(mark>=35 && mark<=50){
            System.out.println("Grade D");
        }
        else{
            System.out.println("Grade F");
        }
    }




    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a mark from 0 to 100: ");
        int mark = sc.nextInt();
        gradeCalculator(mark);
    }
}
