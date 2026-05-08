
package labtask.pkg2;

import java.util.*;

public class prob3 {

   
    public static void main(String[] args) {
        
       String name,department;
       char section;
       int age; 
       double cgpa;
       
       Scanner scan = new Scanner(System.in);
       
       name = scan.nextLine();
       age = scan.nextInt();
       cgpa = scan.nextDouble();
       
       scan.nextLine();  //to clear input buffer problem
       
       department = scan.nextLine();
       section = scan.next().charAt(0);
       
       System.out.println("Name : "+name);
       System.out.println("Age : "+age);
       System.out.println("Section : "+section);
       System.out.println("SGPA : "+cgpa);
       System.out.println("Department : "+department);
       
       
        
    }
    
}
