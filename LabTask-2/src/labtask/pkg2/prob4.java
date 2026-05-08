
package labtask.pkg2;

import java.util.*;

public class prob4 {

    
    public static void main(String[] args) {
        
        int A,B,C,D;
        int m,x,y,z;
        Scanner scan = new Scanner(System.in);
        A = scan.nextInt();
        B = scan.nextInt();
        C = scan.nextInt();
        D = scan.nextInt();
        
        m = (A*B - C*D);
        x = 2*A - B + 3*D;
        y = A*A + B*B - C*C + D*D;
        z = A*A*A + B - C*C;
        
System.out.println("Solution of Equation-1 = "+m);
System.out.println("Solution of Equation-2 = "+x);
System.out.println("Solution of Equation-3 = "+y);
System.out.println("Solution of Equation-4 = "+z);
        
        
    }
    
}
