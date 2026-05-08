
package basicjava;

import java.util.*;

public class forEachloopArray2 {

    
    
    public static void main(String[] args) {
        
         ArrayList <Integer> numbers = new ArrayList<Integer>();
        
        numbers.add(5); //0
        numbers.add(2); //1
        numbers.add(3); //2
        numbers.add(4); //3
        numbers.add(1); //4
        
        System.out.println("Before = "+numbers.toString());
        
        numbers.forEach(num->{
        
            numbers.set(numbers.indexOf(num),num*2);
           
        });  // multiply by 2 all array number
        
        System.out.println("After = "+numbers.toString());
        
    }
    
}
