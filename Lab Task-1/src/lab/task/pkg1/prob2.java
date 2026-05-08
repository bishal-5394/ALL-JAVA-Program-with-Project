
package lab.task.pkg1;

import java.util.Scanner;


public class prob2 {

   
    public static void main(String[] args) {
        
    int num1,num2;
       
    Scanner scan = new Scanner(System.in);
       
    System.out.println("Enter Two Numbers: ");
       
    num1 = scan.nextInt();
    
    num2 = scan.nextInt();
       
    
        //Summation
        System.out.println("Summation is : "+(num1 + num2) );
        //Substraction
          System.out.println("Substraction is : "+(num1 - num2) );
        //Multiplication
          System.out.println("Multiplication is : "+(num1 * num2) );
        //Division
          System.out.println("Division is : "+(num1 / num2 ) );
      
   }
    
}
