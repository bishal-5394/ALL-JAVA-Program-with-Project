
package basicjava;

import java.util.ArrayList;

public class arrayList {

    
    public static void main(String[] args) {
      
        ArrayList <Integer> numbers = new ArrayList<Integer>();
        
        numbers.add(1); //0
        numbers.add(2); //1
        numbers.add(3); //2
        numbers.add(4); //3
        numbers.add(5); //4
        
                System.out.println("Array numbers are : "+numbers.toString());
        
    numbers.remove(3);  // index 3 er array value ke remove krbe

                System.out.println("After remove index 3 array now: "+numbers.toString());
        
                System.out.println("Found Number = "+numbers.get(2)); // index 2 er value get korbe
        
    numbers.remove(Integer.valueOf(2)); //array te jekhane 2 value pabe seita remove krbe
   
                System.out.println("After remove value '2' array now: "+numbers.toString());
   
    // 1 3 5 print korbe cz 2 value matro r aage index 3 er value remove kora hoyeche
    
    numbers.clear();
    
                System.out.println("After clear all value of Array "+numbers.toString());
    // empty array print korbe
    
    }
    
}
