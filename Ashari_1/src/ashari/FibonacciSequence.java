
package ashari;


import java.util.Scanner;

public class FibonacciSequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of terms in the Fibonacci sequence: ");
        int numTerms = scanner.nextInt();
        
        System.out.println("Fibonacci Sequence:");
        for (int i = 0; i < numTerms; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        
        scanner.close();
    }
    
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        
        int fibPrev = 0;
        int fibCurrent = 1;
        int fibNext = 0;
        
        for (int i = 2; i <= n; i++) {
            fibNext = fibPrev + fibCurrent;
            fibPrev = fibCurrent;
            fibCurrent = fibNext;
        }
        
        return fibCurrent;
    }
}

