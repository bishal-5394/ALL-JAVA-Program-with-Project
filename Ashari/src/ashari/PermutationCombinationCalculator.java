
package ashari;

import java.util.Scanner;

public class PermutationCombinationCalculator {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();
        
        System.out.print("Enter the value of r: ");
        int r = scanner.nextInt();
        
        int permutation = calculatePermutation(n, r);
        int combination = calculateCombination(n, r);
        
        System.out.println("Permutation (" + n + "P" + r + "): " + permutation);
        System.out.println("Combination (" + n + "C" + r + "): " + combination);
        
        scanner.close();
    }
    
    public static int calculatePermutation(int n, int r) {
        return factorial(n) / factorial(n - r);
    }
    
    public static int calculateCombination(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }
    
  public static int factorial(int num) {
       if (num == 0 || num == 1) {
            return 1;
        } 
        return num * factorial(num - 1); 
    }
}

