//series1: 1 x 3 x 5 x......x n
//series2: 1^2 x 3^2 x 5^2 x......x n^2
package basicjava;

import java.util.Scanner;


public class SeriesLoop2 {

    
    public static void main(String[] args) {
        
      Scanner input = new Scanner(System.in);
      
        int n, sum =1, add=1; // gunottor dhara tai initial value 1 hobe
        
        System.out.print("Enter the last number: ");
        
        n = input.nextInt();
        
        for (int i = 1; i <=n; i+=2) {
            
            System.out.print(i+"  ");  //for space
            
            sum*=i;
            
            add*=i*i; // for power
        }
        
        System.out.println(); // for new line
        
        System.out.printf("Multiplication sum of series1 : %d\n",sum);
        System.out.printf("Multiplication add of series2 : %d\n",add);
        
    }
    
}

