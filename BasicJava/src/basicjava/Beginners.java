
package basicjava;

import java.util.*;

public class Beginners {

  
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        
System.out.printf("What is Your Name??\n"); // print/println er jaygay printf diyew kora jay.
 
   String name = scan.nextLine();
   
System.out.printf("Hello %s. How are You??\n",name);

   int age = scan.nextInt();

System.out.printf("%d is an excellent age to start programming\n",age);


   scan.close();
       
    }
    
}
