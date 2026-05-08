
package labtask.pkg2;

import java.util.*;

public class prob6 {

    public static void main(String[] args) {
        
        int marks;
        
        Scanner scan = new Scanner(System.in);
        
        marks = scan.nextInt();
        
        System.out.printf("GRADE\tGrade POint Equivalent\t\tRemarks\n");
        
        
        if(marks>=80)
            System.out.printf("A+\t\t4.00\t\t\tOutstanding\n\n");
        else if(marks<80 && marks>=75)
             System.out.printf("A\t\t3.75\t\t\tExcellent\n\n");
        else if (marks<75 && marks>=70)
             System.out.printf("A-\t\t3.50\t\t\tVery Good\n\n");
        else if(marks<70 && marks>=65)
             System.out.printf("B+\t\t3.25\t\t\tGood\n\n");
        else if(marks<65 && marks>=60)
            System.out.printf("B\t\t3.00\t\t\tSatisfactory\n\n");
        else if(marks<60 && marks>=55)
            System.out.printf("B-\t\t2.75\t\t\tAbove Average\n\n");
        else if(marks<55 && marks>=50)
            System.out.printf("C+\t\t2.50\t\t\tAverage\n\n");
        else if(marks<50 && marks>=45)
            System.out.printf("C\t\t2.25\t\t\tBelow Average\n\n");
        else if(marks<45 && marks>=40)
            System.out.printf("D\t\t2.00\t\t\tPass\n\n");
        else
            System.out.printf("F\t\t0.00\t\t\tFail\n\n");
        }
    
}
