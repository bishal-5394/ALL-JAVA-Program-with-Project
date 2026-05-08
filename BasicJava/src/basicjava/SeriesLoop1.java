
//series1: 1+3+5+7+......+n
//series2: 1^2 + 3^2 + 5^2 + 7^2 +......+n^2 

package basicjava;

import java.util.Scanner;

public class SeriesLoop1 {

   
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int n, sum =0, add=0;
        
        System.out.print("Enter the last number: ");
        
        n = input.nextInt();
        
        for (int i = 1; i <=n; i+=2) {
            
            System.out.print(i+"  ");  //for space
            
            sum+=i;
            
            add+=i*i; // for power
        }
        
        System.out.println(); // for new line
        
        System.out.printf("Summation of series1 : %d\n",sum);
        System.out.printf("Addition of series2 : %d\n",add);
        
    }
    
}
