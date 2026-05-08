
package labtask.pkg2;

import java.util.*;

public class prob5 {

   
    public static void main(String[] args) {
        
        int A,B,C;
        
        Scanner scan = new Scanner(System.in);
        
            System.out.println("A = "); 
             A = scan.nextInt();
               
            System.out.println("B= "); 
                B = scan.nextInt();
            System.out.println("C = "); 
                C = scan.nextInt();
                
          if(A>B && A>C)
              System.out.printf("Maximum value is = %d\n",A);
          
          else if (B>C)
                System.out.printf("Maximum value is = %d\n",B);
          else
              System.out.printf("Maximum value is = %d\n",C);
              
    }
    
}
