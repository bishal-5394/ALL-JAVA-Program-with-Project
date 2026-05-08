

package labtask.pkg2;

import java.util.*;

public class prob8 {

    public static void main(String[] args) {
        
        int i,n;
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Input a Number: ");
        
            n = scan.nextInt();
                
            for(i=1; i<=10;++i)
                
            System.out.printf("%d x %d = %d\n",n,i,n*i);
    }
    
}
