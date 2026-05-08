
package basicjava;

import java.util.*;

public class ThreeMethodArraylist {

    
    public static void main(String[] args) {
        
        ArrayList <Integer> numbers = new ArrayList<Integer>();
        
        numbers.add(5); //0
        numbers.add(2); //1
        numbers.add(3); //2
        numbers.add(4); //3
        numbers.add(1); //4
        
         System.out.println("Size of array is : "+numbers.size());
         
        System.out.println("Belongs number '3' array is : "+numbers.contains(Integer.valueOf(3)));
    //boolean value return korbe true
    
     System.out.println("Array Empty or Not? : "+numbers.isEmpty());
    // False print korbe karon array empty na
    }
    
}
