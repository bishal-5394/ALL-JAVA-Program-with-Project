
package lab.task.pkg1;

import java.util.Scanner;


public class prob4 {

    
     public static void main(String[] args) {
        double R;
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter Radius: ");
        
                 R = scan.nextDouble();
                 
         double A = ((3.1416)*(R*R));  
         
          System.out.printf("Area of the Circle is: %.2f\n",A);
                 
        
    }
    
}