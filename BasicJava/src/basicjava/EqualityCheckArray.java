
package basicjava;

import java.util.Arrays;

public class EqualityCheckArray {

    
    public static void main(String[] args) {
        
        int num[] = { 1,2,3,4,5};
        
        int CopyOfnum[]= Arrays.copyOf(num,num.length );
        
        System.out.println(num==CopyOfnum);  //false bt we know it,s true so we follow bellow line
        
          System.out.println(Arrays.equals(num, CopyOfnum)); // check both same or not bt boolean value
    }
    
}
