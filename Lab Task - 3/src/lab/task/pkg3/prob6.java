
package lab.task.pkg3;

import java.util.Scanner;

public class prob6 {

  
  public static void main(String[] args) {
      
      double result;
      
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter a positive integer : ");
        
        int n = scan.nextInt();

        for (int i = 0; i <= n; i++) {
            
             result = Math.pow(2, i);
            
            System.out.println("2^" + i + " = " + result);
        }
    }
}







