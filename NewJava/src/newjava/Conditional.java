
package newjava;

import java.util.*;

public class Conditional {

    
    public static void main(String[] args) {
        
    Scanner scan = new Scanner(System.in);
    
    System.out.println("Take a Value : ");
    
    int n = scan.nextInt();
    
    if(n%2==0)
    
   System.out.println("The number is EVEN");
        
    
    else
    {
    if(n>0)
         System.out.println("Positive ODD Number ");
    else
        System.out.println("Negative ODD Number");
         }
    }
    
}

