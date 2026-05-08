
package basicjava;

import java.util.*;

public class ForEachLoopArraylist {

    public static void main(String[] args) {
         ArrayList <Integer> numbers = new ArrayList<Integer>();
        
        numbers.add(5); //0
        numbers.add(2); //1
        numbers.add(3); //2
        numbers.add(4); //3
        numbers.add(1); //4
        
        numbers.forEach(num->{
            
            System.out.println(num*2); // array number gula ke 2 diye multiply korbe
        });
        
            System.out.println("Main array list = "+numbers.toString());
    
               //main array gula print korbe
    }
    
}
