
package basicjava;

import java.util.Scanner;

public class SumOfOddNumbers {

   
    public static void main(String[] args) {
        
        int n,m,i,sum = 0;
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter 1st number: ");
        n = input.nextInt();
        
        System.out.print("Enter 2nd number: ");
        m = input.nextInt();
        
        System.out.print("Sum of Odd numbers from "+n+" to "+m+" is : ");
        
        for ( i = n; i <= m; i++) {
            
           if(i%2==1)
              
                sum+=i;
             }
         System.out.println(sum); 
        
        }
}
