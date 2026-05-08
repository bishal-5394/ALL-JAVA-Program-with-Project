
package labtask.pkg2;

import java.util.*;

public class prob10 {

    public static void main(String[] args) {
   
        int x,num,i,j;
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Test Case = ");
        
        x = scan.nextInt();
        
        for(i=0; i<x; ++i)
        { 
           num = scan.nextInt();
    
            boolean mark = false;
            
            for ( j = 2; j <= num/2; ++j) {
              // condition for nonprime number
              
            if (num % j == 0) {
                
              mark = true;
              
                break;
            }
        }

        if (!mark)
            System.out.println(num + " is a prime number.");
      
        else
            System.out.println(num + " is not a prime number.");
    }
  }
}
