
package basicjava;

import java.util.*;

public class LogicalOperator {

    public static void main(String[] args) {
        int age;
    System.out.println("Enter an Age : ");
        
        Scanner scan = new Scanner(System.in);
        age = scan.nextInt();
        
    System.out.println(age>=18 && age<=40);
    
            
    System.out.println(age<=18 || age>=40);
    
        boolean student = true;
        boolean LibraryMember = false;
    
    System.out.println(student || LibraryMember);
    
    System.out.println(!student );
    System.out.println(!LibraryMember);
        
    }
    
}
