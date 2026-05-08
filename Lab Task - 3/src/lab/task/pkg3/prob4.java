
package lab.task.pkg3;

import java.util.Scanner;

public class prob4 {

  
 public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double n;

        System.out.print("Enter any Number: ");
        n = input.nextDouble();
        
        System.out.println("Absolute Value is : " + Math.abs(n));
        System.out.println("Floor Value is : " + Math.floor(n));
        System.out.println("Ceil Value is : " + Math.ceil(n));
        System.out.println("Round Value is : " + Math.round(n));
        System.out.println("Square Root Value is : " + Math.sqrt(n));

    }

}

