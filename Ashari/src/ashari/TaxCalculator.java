
package ashari;

import java.util.Scanner;

public class TaxCalculator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your annual income: $");
        double income = scanner.nextDouble();
        
        double tax = calculateTax(income);
        
        System.out.println("Your annual income tax is: $" + tax);
        
        scanner.close();
    }
    
    public static double calculateTax(double income) {
        double taxRate = 0.15; // Example tax rate of 15%
        return income * taxRate;
    }
}

