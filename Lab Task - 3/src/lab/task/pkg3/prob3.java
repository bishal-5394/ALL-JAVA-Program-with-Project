
package lab.task.pkg3;

import java.util.*;


public class prob3 {

  
      public static void main(String[] args) {
          
        Scanner input = new Scanner(System.in);
        
        int n;

        System.out.println("How many Studetns CGPA you want to insert?");
        n = input.nextInt();
        
        double cgpa[] = new double[n];
        
        System.out.printf("Enter %d array elements\n", n);
        for (int i = 0; i < n; i++) {

            cgpa[i] = input.nextDouble();
        }
        double maximum = cgpa[0];
        for (int i = 1; i < n; i++) {

            if (maximum < cgpa[i]) {
                maximum = cgpa[i];
            }
        }
        System.out.println("Largest CGPA = " + maximum);
        double minimum = cgpa[0];
        for (int i = 1; i < n; i++) {
            if (minimum > cgpa[i]) {
                minimum = cgpa[i];
            }
        }
        System.out.println("Smallest CGPA = " + minimum);

    }
    
}

