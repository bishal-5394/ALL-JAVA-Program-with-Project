
package basicjava;

import java.util.ArrayList;
import java.util.Comparator;

public class ShortingArraylist {

    
    public static void main(String[] args) {
        
        ArrayList <Integer> numbers = new ArrayList<Integer>();
        
        numbers.add(5); //0
        numbers.add(2); //1
        numbers.add(3); //2
        numbers.add(4); //3
        numbers.add(1); //4
        
        numbers.sort(Comparator.naturalOrder());
        
          System.out.println("After Sorting Updated Array "+numbers.toString());
    
     numbers.sort(Comparator.reverseOrder());
     
          System.out.println("After Reverse Updated Array "+numbers.toString());
    }
    
}
